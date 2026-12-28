package defpackage;
public final class i2a {
    public static final i2a a;
    public static final i2a b;
    public static final i2a c;
    public static final i2a[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new i2a[]{r0, r1, r3};
    }

    public static i2a valueOf(String str) {
        return (i2a) Enum.valueOf(i2a.class, str);
    }

    public static i2a[] values() {
        return (i2a[]) d.clone();
    }
}
