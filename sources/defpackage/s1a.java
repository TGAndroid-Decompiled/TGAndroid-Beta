package defpackage;
public final class s1a {
    public static final s1a a;
    public static final s1a b;
    public static final s1a c;
    public static final s1a[] d;

    static {
        ?? r0 = new Enum("NETWORK_UNMETERED", 0);
        a = r0;
        ?? r1 = new Enum("DEVICE_IDLE", 1);
        b = r1;
        ?? r3 = new Enum("DEVICE_CHARGING", 2);
        c = r3;
        d = new s1a[]{r0, r1, r3};
    }

    public static s1a valueOf(String str) {
        return (s1a) Enum.valueOf(s1a.class, str);
    }

    public static s1a[] values() {
        return (s1a[]) d.clone();
    }
}
