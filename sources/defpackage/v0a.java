package defpackage;
public final class v0a {
    public static final v0a a;
    public static final v0a b;
    public static final v0a c;
    public static final v0a[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new v0a[]{r0, r1, r3};
    }

    public static v0a valueOf(String str) {
        return (v0a) Enum.valueOf(v0a.class, str);
    }

    public static v0a[] values() {
        return (v0a[]) d.clone();
    }
}
