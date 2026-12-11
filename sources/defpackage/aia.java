package defpackage;
public final class aia {
    public static final aia a;
    public static final aia b;
    public static final aia[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new aia[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static aia valueOf(String str) {
        return (aia) Enum.valueOf(aia.class, str);
    }

    public static aia[] values() {
        return (aia[]) c.clone();
    }
}
