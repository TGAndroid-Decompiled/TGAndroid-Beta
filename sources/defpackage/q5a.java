package defpackage;
public final class q5a {
    public static final q5a a;
    public static final q5a b;
    public static final q5a[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new q5a[]{r0, r1};
    }

    public static q5a valueOf(String str) {
        return (q5a) Enum.valueOf(q5a.class, str);
    }

    public static q5a[] values() {
        return (q5a[]) c.clone();
    }
}
