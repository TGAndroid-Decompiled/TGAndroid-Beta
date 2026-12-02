package defpackage;
public final class g0a {
    public static final g0a a;
    public static final g0a b;
    public static final g0a[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new g0a[]{r0, r1};
    }

    public static g0a valueOf(String str) {
        return (g0a) Enum.valueOf(g0a.class, str);
    }

    public static g0a[] values() {
        return (g0a[]) c.clone();
    }
}
