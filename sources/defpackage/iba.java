package defpackage;
public final class iba {
    public static final iba a;
    public static final iba b;
    public static final iba c;
    public static final iba[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new iba[]{r0, r1, r3};
    }

    public static iba valueOf(String str) {
        return (iba) Enum.valueOf(iba.class, str);
    }

    public static iba[] values() {
        return (iba[]) d.clone();
    }
}
