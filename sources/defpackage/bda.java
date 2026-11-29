package defpackage;
public final class bda {
    public static final bda a;
    public static final bda b;
    public static final bda[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new bda[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static bda valueOf(String str) {
        return (bda) Enum.valueOf(bda.class, str);
    }

    public static bda[] values() {
        return (bda[]) c.clone();
    }
}
