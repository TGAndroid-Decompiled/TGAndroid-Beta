package defpackage;
public final class t3a {
    public static final t3a a;
    public static final t3a b;
    public static final t3a[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new t3a[]{r0, r1};
    }

    public static t3a valueOf(String str) {
        return (t3a) Enum.valueOf(t3a.class, str);
    }

    public static t3a[] values() {
        return (t3a[]) c.clone();
    }
}
