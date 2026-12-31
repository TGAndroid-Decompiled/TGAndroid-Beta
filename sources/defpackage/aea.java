package defpackage;
public final class aea {
    public static final aea a;
    public static final aea b;
    public static final aea[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new aea[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static aea valueOf(String str) {
        return (aea) Enum.valueOf(aea.class, str);
    }

    public static aea[] values() {
        return (aea[]) c.clone();
    }
}
