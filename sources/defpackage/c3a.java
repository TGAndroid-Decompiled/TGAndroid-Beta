package defpackage;
public final class c3a {
    public static final c3a a;
    public static final c3a b;
    public static final c3a c;
    public static final c3a[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new c3a[]{r0, r1, r3};
    }

    public static c3a valueOf(String str) {
        return (c3a) Enum.valueOf(c3a.class, str);
    }

    public static c3a[] values() {
        return (c3a[]) d.clone();
    }
}
