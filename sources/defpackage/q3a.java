package defpackage;
public final class q3a {
    public static final q3a a;
    public static final q3a b;
    public static final q3a[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new q3a[]{r0, r1};
    }

    public static q3a valueOf(String str) {
        return (q3a) Enum.valueOf(q3a.class, str);
    }

    public static q3a[] values() {
        return (q3a[]) c.clone();
    }
}
