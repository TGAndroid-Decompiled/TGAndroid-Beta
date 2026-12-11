package defpackage;
public final class k2a {
    public static final k2a a;
    public static final k2a b;
    public static final k2a[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new k2a[]{r0, r1};
    }

    public static k2a valueOf(String str) {
        return (k2a) Enum.valueOf(k2a.class, str);
    }

    public static k2a[] values() {
        return (k2a[]) c.clone();
    }
}
