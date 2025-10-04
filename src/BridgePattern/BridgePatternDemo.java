package BridgePattern;

interface Remote {
    void power();
    void volumeUp();
    void volumeDown();
}


interface Device {
    void turnOn();
    void turnOff();
    void setVolume(int volume);
    int getVolume();
    boolean isEnabled();
}


class TV implements Device {
    private boolean on = false;
    private int volume = 30;

    @Override
    public void turnOn() {
        on = true;
        System.out.println("BridgePattern.TV is now ON");
    }

    @Override
    public void turnOff() {
        on = false;
        System.out.println("BridgePattern.TV is now OFF");
    }

    @Override
    public void setVolume(int volume) {
        this.volume = Math.max(0, Math.min(100, volume));
        System.out.println("BridgePattern.TV volume set to " + this.volume);
    }

    @Override
    public int getVolume() {
        return volume;
    }

    @Override
    public boolean isEnabled() {
        return on;
    }
}

class Radio implements Device {
    private boolean on = false;
    private int volume = 50;

    @Override
    public void turnOn() {
        on = true;
        System.out.println("BridgePattern.Radio is now ON");
    }

    @Override
    public void turnOff() {
        on = false;
        System.out.println("BridgePattern.Radio is now OFF");
    }

    @Override
    public void setVolume(int volume) {
        this.volume = Math.max(0, Math.min(100, volume));
        System.out.println("BridgePattern.Radio volume set to " + this.volume);
    }

    @Override
    public int getVolume() {
        return volume;
    }

    @Override
    public boolean isEnabled() {
        return on;
    }
}


class BasicRemote implements Remote {
    protected Device device;

    public BasicRemote(Device device) {
        this.device = device;
    }

    @Override
    public void power() {
        if (device.isEnabled()) {
            device.turnOff();
        } else {
            device.turnOn();
        }
    }

    @Override
    public void volumeUp() {
        device.setVolume(device.getVolume() + 10);
    }

    @Override
    public void volumeDown() {
        device.setVolume(device.getVolume() - 10);
    }
}


class AdvancedRemote extends BasicRemote {

    public AdvancedRemote(Device device) {
        super(device);
    }

    public void mute() {
        device.setVolume(0);
        System.out.println("BridgePattern.Device muted.");
    }
}


public class BridgePatternDemo {
    public static void main(String[] args) {
        Device tv = new TV();
        Remote remote = new BasicRemote(tv);

        System.out.println(" Testing BridgePattern.TV with Basic BridgePattern.Remote ");
        remote.power();
        remote.volumeUp();
        remote.volumeDown();
        remote.power();

        Device radio = new Radio();
        AdvancedRemote advancedRemote = new AdvancedRemote(radio);

        System.out.println("\n Testing BridgePattern.Radio with Advanced BridgePattern.Remote ");
        advancedRemote.power();
        advancedRemote.volumeUp();
        advancedRemote.mute();
        advancedRemote.power();
    }
}
