package defpackage;
public final class g1a {
    public static final g1a a;
    public static final g1a b;
    public static final g1a c;
    public static final g1a[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new g1a[]{r0, r1, r3};
    }

    public static g1a valueOf(String str) {
        return (g1a) Enum.valueOf(g1a.class, str);
    }

    public static g1a[] values() {
        return (g1a[]) d.clone();
    }
}
