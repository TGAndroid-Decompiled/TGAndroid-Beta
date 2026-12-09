package defpackage;
public final class t2a {
    public static final t2a a;
    public static final t2a b;
    public static final t2a[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new t2a[]{r0, r1};
    }

    public static t2a valueOf(String str) {
        return (t2a) Enum.valueOf(t2a.class, str);
    }

    public static t2a[] values() {
        return (t2a[]) c.clone();
    }
}
