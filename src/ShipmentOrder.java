public abstract class ShipmentOrder implements SummaryPrintable {
    private final String orderNumber;
    private final String customerName;
    private final double distanceKm;
    private final double baseFee;
    private final boolean insured;

    protected double lastCalculatedPrice;

    public ShipmentOrder(String orderNumber, String customerName, double distanceKm, double baseFee, boolean insured){
        this.orderNumber = orderNumber;
        this.customerName = customerName;
        this.distanceKm = distanceKm;
        this.baseFee = baseFee;
        this.insured = insured;
    }
    public String getOrderNumber(){
        return orderNumber;
    }

    public String getCustomerName() {
        return customerName;
    }

    public double getDistanceKm() {
        return distanceKm;
    }

    public double getBaseFee() {
        return baseFee;
    }

    public boolean isInsured() {
        return insured;
    }
    public final void processOrder() {
        validateOrder();
        validateSpecificRules();

        double price = calculateBasePrice();
        price += calculateAdditionalFee();
        price = applyInsurance(price);
        price = applyBusinessDiscount(price);

        lastCalculatedPrice = price;
        printProcessingResult();
    }
    private void validateOrder(){
        if (orderNumber == null || orderNumber.isEmpty()){
            throw new IllegalArgumentException("Order number cannot be empty ");
        }
        if (customerName == null || customerName.isEmpty()){
            throw new IllegalArgumentException("Customer name cannot be empty ");
        }
        if (distanceKm <= 0){
            throw new IllegalArgumentException("Distance must be positive ");
        }
        if (baseFee < 0){
            throw new IllegalArgumentException(("Base fee cannot be negative ");
        }
    }
    protected void validateSpecificRules(){

    }
    private double applyInsurance(double price){
        if (insured){
            return price * 1.07;
        }
        return price;
    }
    protected double applyBusinessDiscount(double price){
        return price;
    }
    private void printProcessingResult(){
        System.out.println("Processed order " + orderNumber +  " (" + getShipmentType() + ") for " + customerName +
                ". Final price: " + lastCalculatedPrice + " PLN");
    }
    @Override
    public String buildSummaryLine() {
        return orderNumber + " | " + customerName + " | " +
                getShipmentType() + " | " +
                String.format("%.2f PLN", lastCalculatedPrice);
    }
    protected abstract double calculateBasePrice();
    protected abstract double calculateAdditionalFee();
    public abstract String getShipmentType();
}
