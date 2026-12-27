package defpackage;
public final class s6a {
    public static final s6a a;
    public static final s6a b;
    public static final s6a c;
    public static final s6a[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new s6a[]{r0, r1, r3};
    }

    public static s6a valueOf(String str) {
        return (s6a) Enum.valueOf(s6a.class, str);
    }

    public static s6a[] values() {
        return (s6a[]) d.clone();
    }
}
