import java.util.*;
import java.io.*;

// Stock class
class Stock {
    String symbol;
    double price;

    Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
}

// Transaction class
class Transaction {
    String type;
    String stock;
    int quantity;
    double price;

    Transaction(String type, String stock, int quantity, double price) {
        this.type = type;
        this.stock = stock;
        this.quantity = quantity;
        this.price = price;
    }
}

// Portfolio class
class Portfolio {
    HashMap<String, Integer> holdings = new HashMap<>();
    ArrayList<Transaction> history = new ArrayList<>();

    void buy(Stock stock, int qty) {
        holdings.put(stock.symbol,
                holdings.getOrDefault(stock.symbol, 0) + qty);
        history.add(new Transaction("BUY", stock.symbol, qty, stock.price));
        System.out.println("Stock bought successfully.");
    }

    void sell(Stock stock, int qty) {
        int current = holdings.getOrDefault(stock.symbol, 0);
        if (current < qty) {
            System.out.println("Not enough shares to sell.");
            return;
        }
        holdings.put(stock.symbol, current - qty);
        history.add(new Transaction("SELL", stock.symbol, qty, stock.price));
        System.out.println("Stock sold successfully.");
    }

    void showPortfolio() {
        System.out.println("\n--- Portfolio ---");
        if (holdings.isEmpty()) {
            System.out.println("No stocks owned.");
        }
        for (String s : holdings.keySet()) {
            System.out.println(s + " : " + holdings.get(s) + " shares");
        }
    }

    void saveToFile() {
        try {
            FileWriter fw = new FileWriter("portfolio.txt");
            for (Transaction t : history) {
                fw.write(t.type + " " + t.stock + " "
                        + t.quantity + " @ " + t.price + "\n");
            }
            fw.close();
            System.out.println("Portfolio saved to portfolio.txt");
        } catch (IOException e) {
            System.out.println("File error.");
        }
    }
}

// User class
class User {
    String name;
    Portfolio portfolio = new Portfolio();

    User(String name) {
        this.name = name;
    }
}

// Main class
public class StockTradingPlatform {

    static ArrayList<Stock> market = new ArrayList<>();

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Market data
        market.add(new Stock("AAPL", 180));
        market.add(new Stock("GOOG", 2800));
        market.add(new Stock("TSLA", 700));

        System.out.print("Enter user name: ");
        User user = new User(sc.nextLine());

        int choice;
        do {
            System.out.println("\n===== STOCK TRADING PLATFORM =====");
            System.out.println("1. View Market Data");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Save Portfolio");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    showMarket();
                    break;
                case 2:
                    trade(sc, user, true);
                    break;
                case 3:
                    trade(sc, user, false);
                    break;
                case 4:
                    user.portfolio.showPortfolio();
                    break;
                case 5:
                    user.portfolio.saveToFile();
                    break;
                case 0:
                    System.out.println("Thank you for trading!");
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 0);

        sc.close();
    }

    static void showMarket() {
        System.out.println("\n--- Market Data ---");
        for (int i = 0; i < market.size(); i++) {
            Stock s = market.get(i);
            System.out.println((i + 1) + ". " + s.symbol + " - $" + s.price);
        }
    }

    static void trade(Scanner sc, User user, boolean isBuy) {
        showMarket();
        System.out.print("Select stock number: ");
        int index = sc.nextInt() - 1;
        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        if (index < 0 || index >= market.size()) {
            System.out.println("Invalid stock selection.");
            return;
        }

        Stock stock = market.get(index);
        if (isBuy)
            user.portfolio.buy(stock, qty);
        else
            user.portfolio.sell(stock, qty);
    }
}

