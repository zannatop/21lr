interface Transport {
    void deliver();
}
class Gruzovik implements Transport {
    public void deliver() {
        System.out.println("Доставка по дороге с помощью грузовика");
    }
}

class Sudno implements Transport {
    public void deliver() {
        System.out.println("Доставка по морю с помощью судна");
    }
}

class Samolet implements Transport {
    public void deliver() {
        System.out.println("Доставка по воздуху с помощью самолета");
    }
}

abstract class Logistics {
    public abstract Transport createTransport();

    public void planDelivery() {
        Transport transport = createTransport();
        transport.deliver();
    }
}
class RoadLogistics extends Logistics {
    public Transport createTransport() {
        return new Gruzovik();
    }
}

class SeaLogistics extends Logistics {
    public Transport createTransport() {
        return new Sudno();
    }
}

class AirLogistics extends Logistics {
    public Transport createTransport() {
        return new Samolet();
    }
}
public class Main {
    public static void main(String[] args) {
        Logistics logistics;

        logistics = new RoadLogistics();
        logistics.planDelivery();

        logistics = new SeaLogistics();
        logistics.planDelivery();

        logistics = new AirLogistics();
        logistics.planDelivery();
    }
}