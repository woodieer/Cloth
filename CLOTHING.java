import java.util.*;
 public class Clothing {
    String type;
    String size;
    String color;
    double price;

    public Clothing(String type, String size, String color, double price) {
        this.type = type;
        this.size = size;
        this.color = color;
        this.price = price;
    }

    public double getSeasonDiscount(String season) {
        if (season.equalsIgnoreCase("summer")) {
            return price * 0.8;
        }
        return price;
    }

    @Override
    public String toString() {
        return ( type + " " + size + " " + color + " " + price +);
    }
    
}
class TShirt extends Clothing{
    public TShirt (String type, String size, String color, double price){
        super("TShirt", size, color, price);
        
        
    }
}
class Jacket extends Clothing{
    public Jacket (String type, String size, String color, double price){
        super("Jacket", size, color, price);
        
    }
}
class Dress extends Clothing{
    public Dress (String type, String size, String color, double price){
        super("Dress", size, color, price); 
    }
}


public class FashionStore {
    private List<Clothing> items = new ArrayList<>();

    public void addItem(Clothing c) {
        items.add(c);
    }

    public void showAll() {
        for (Clothing c : items) {
            System.out.println(c);
        }
    }

    public void removeByType(String type) {
        items.removeIf(c -> c.type.equalsIgnoreCase(type));
    }

    public void filterByPrice(double maxPrice) {
        for (Clothing c : items) {
            if (c.price <= maxPrice) {
                System.out.println(c);
            }
        }
    }
}
public class Main {
    public static void main(String[] args) {
        FashionStore store = new FashionStore();

        store.addItem(new TShirt("M", "Red", 1500));
        store.addItem(new Dress("S", "Blue", 3000));
        store.addItem(new Jacket("L", "Yellow", 5000));

        System.out.println("All clothes:");
        store.showAll();

        System.out.println("\nSummer sale:");
        for (Clothing c : store.items) {
            c.summerDiscount();
        }
        store.showAll();

        System.out.println("\nФильтр по цене (до 3000):");
        store.filterByPrice(3000);
    }
}