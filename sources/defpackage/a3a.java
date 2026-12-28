package defpackage;
public final class a3a {
    public static final a3a a;
    public static final a3a b;
    public static final a3a[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new a3a[]{r0, r1};
    }

    public static a3a valueOf(String str) {
        return (a3a) Enum.valueOf(a3a.class, str);
    }

    public static a3a[] values() {
        return (a3a[]) c.clone();
    }
}
