package stock.trading.platform;
import java.util.ArrayList;
import java.util.Scanner;

class Stock{
    String name;
    double price;
    
    Stock(String name, double price){
        this.name = name;
        this.price = price;
    }
    
    void displayStock(){
        System.out.println(name + " - Price: $" + price);      
    }
}
class Portfolio{
    double balance = 10000; // Starting money.
    ArrayList<String> ownedStocks = new ArrayList<>();
    ArrayList<Double> ownedPrices = new ArrayList<>();
    
    public void showPortfolio(){
        System.out.println("Displaying portfolio....");
    }
    void buyStock(Stock stock) {
        if(balance >= stock.price){
           balance -= stock.price;
           ownedStocks.add(stock.name);
           ownedPrices.add(stock.price);
           System.out.println("Stock purchased successfully!");          
        }
        else {
            System.out.println("Insufficient balance!");
        }
    }
    void sellStock(String stockName){
        int index = ownedStocks.indexOf(stockName);
        
        if(index != -1){
            
        }
    }
}
public class StockTradingPlatform {
         static Scanner sc = new Scanner(System.in);
         static ArrayList<Stock> market = new ArrayList<>();
         static Portfolio portfolio = new Portfolio();
   
    public static void main(String[] args) {
       
        // Add sample market stocks.
        market.add(new Stock("Apple ", 150));
        market.add(new Stock("Tesla ", 200));
        market.add(new Stock("Amazon ", 300));
        market.add(new Stock("Google ", 250));
        
        int choice;
        
        do{
            System.out.println("\n ===== STOCK TRADING PLATFORM =====");
                System.out.println("1. View Market Data");
                System.out.println("2. Buy Stock");
                System.out.println("3. Sell Stock");
                System.out.println("4. View Portfolio");
                System.out.println("5. Exit");
                System.out.println("Enter your choice: ");
                
                choice = sc.nextInt();
                
                switch (choice) {
                    case 1:
                        viewMarket();
                        break;
                    case 2:
                        buyStock();
                        break;
                    case 3:
                        sellStock();
                        break;
                    case 4:
                        portfolio.showPortfolio();
                        break;
                    case 5:
                        System.out.println("Thank You!");
                        break;
                    default:
                                System.out.println("Invalid choice!");     
                }
        }
        while(choice != 5 );
    }
    static void viewMarket(){
        System.out.println("\n---- Market Data ----");
        for (Stock s : market) {
            s.displayStock();
        }
    }
    static void buyStock() {
        sc.nextLine();
        System.out.println("Enter stock name to buy: ");
        String name = sc.nextLine();
        
        for(Stock s : market) {
            if(s.name.equalsIgnoreCase(name)) {
                portfolio.buyStock(s);
                return;
            }
        }
         System.out.println("Stock not found!");
    }
    static void sellStock() {
        sc.nextLine();
        System.out.println("Enter stock name to sell: ");
        String name = sc.nextLine();
       
        portfolio.sellStock(name);
        
    } 
}

