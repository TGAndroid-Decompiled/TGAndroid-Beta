package defpackage;
public final class b2a {
    public static final b2a a;
    public static final b2a b;
    public static final b2a c;
    public static final b2a[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new b2a[]{r0, r1, r3};
    }

    public static b2a valueOf(String str) {
        return (b2a) Enum.valueOf(b2a.class, str);
    }

    public static b2a[] values() {
        return (b2a[]) d.clone();
    }
}
