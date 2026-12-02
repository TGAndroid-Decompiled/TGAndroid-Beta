package defpackage;
public final class oz9 {
    public static final oz9 a;
    public static final oz9 b;
    public static final oz9 c;
    public static final oz9[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new oz9[]{r0, r1, r3};
    }

    public static oz9 valueOf(String str) {
        return (oz9) Enum.valueOf(oz9.class, str);
    }

    public static oz9[] values() {
        return (oz9[]) d.clone();
    }
}
