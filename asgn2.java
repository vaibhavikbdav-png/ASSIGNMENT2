class asgn2 {

    int itemId;
    String itemName;
    double price;

    static String cafeteriaName = "UCampus Cafeteria";
    static double serviceCharge = 10.0;
    static int totalFoodItems = 0;

    void addFoodItem(int id, String nm, double p) {
        itemId = id;
        itemName = nm;
        price = p;
        totalFoodItems++;
    }

    double calculateFinalPrice() {
        return price + (price * serviceCharge / 100);
    }

    void displayItemDetails() {
        System.out.println("Item ID : " + itemId);
        System.out.println("Item Name : " + itemName);
        System.out.println("Price : " + price);
        System.out.println("Final Price : " + calculateFinalPrice());
        System.out.println();
    }

    static void changeServiceCharge(double ch) {
        serviceCharge = ch;
    }

    static void displayCafeteriaDetails() {
        System.out.println("Cafeteria : " + cafeteriaName);
        System.out.println("Service Charge : " + serviceCharge + "%");
        System.out.println("Total Food Items : " + totalFoodItems);
        System.out.println();
    }

    public static void main(String[] args) {

        FoodItem f1 = new FoodItem();
        FoodItem f2 = new FoodItem();
        FoodItem f3 = new FoodItem();

        f1.addFoodItem(101, "Veg Sandwich", 80);
        f2.addFoodItem(102, "Cold Coffee", 120);
        f3.addFoodItem(103, "Paneer Wrap", 150);

        FoodItem.displayCafeteriaDetails();

        f1.displayItemDetails();
        f2.displayItemDetails();
        f3.displayItemDetails();

        FoodItem.changeServiceCharge(15);

        System.out.println("After Updating Service Charge\n");

        f1.displayItemDetails();
        f2.displayItemDetails();
        f3.displayItemDetails();
    }
}