package defpackage;
public final class e3a {
    public static final e3a a;
    public static final e3a b;
    public static final e3a c;
    public static final e3a[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new e3a[]{r0, r1, r3};
    }

    public static e3a valueOf(String str) {
        return (e3a) Enum.valueOf(e3a.class, str);
    }

    public static e3a[] values() {
        return (e3a[]) d.clone();
    }
}
