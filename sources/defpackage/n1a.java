package defpackage;
public final class n1a {
    public static final n1a a;
    public static final n1a b;
    public static final n1a[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new n1a[]{r0, r1};
    }

    public static n1a valueOf(String str) {
        return (n1a) Enum.valueOf(n1a.class, str);
    }

    public static n1a[] values() {
        return (n1a[]) c.clone();
    }
}
