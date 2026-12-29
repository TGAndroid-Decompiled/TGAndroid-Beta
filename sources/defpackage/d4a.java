package defpackage;
public final class d4a {
    public static final d4a a;
    public static final d4a b;
    public static final d4a c;
    public static final d4a[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new d4a[]{r0, r1, r3};
    }

    public static d4a valueOf(String str) {
        return (d4a) Enum.valueOf(d4a.class, str);
    }

    public static d4a[] values() {
        return (d4a[]) d.clone();
    }
}
