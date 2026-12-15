package defpackage;
public final class lja {
    public static final lja a;
    public static final lja b;
    public static final lja[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new lja[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static lja valueOf(String str) {
        return (lja) Enum.valueOf(lja.class, str);
    }

    public static lja[] values() {
        return (lja[]) c.clone();
    }
}
