package defpackage;
public final class pja {
    public static final pja a;
    public static final pja b;
    public static final pja[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new pja[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static pja valueOf(String str) {
        return (pja) Enum.valueOf(pja.class, str);
    }

    public static pja[] values() {
        return (pja[]) c.clone();
    }
}
