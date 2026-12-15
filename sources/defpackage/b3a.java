package defpackage;
public final class b3a {
    public static final b3a a;
    public static final b3a b;
    public static final b3a c;
    public static final b3a[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new b3a[]{r0, r1, r3};
    }

    public static b3a valueOf(String str) {
        return (b3a) Enum.valueOf(b3a.class, str);
    }

    public static b3a[] values() {
        return (b3a[]) d.clone();
    }
}
