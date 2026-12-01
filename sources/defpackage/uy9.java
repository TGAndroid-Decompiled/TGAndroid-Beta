package defpackage;
public final class uy9 {
    public static final uy9 a;
    public static final uy9 b;
    public static final uy9 c;
    public static final uy9[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new uy9[]{r0, r1, r3};
    }

    public static uy9 valueOf(String str) {
        return (uy9) Enum.valueOf(uy9.class, str);
    }

    public static uy9[] values() {
        return (uy9[]) d.clone();
    }
}
