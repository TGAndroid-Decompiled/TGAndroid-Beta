package defpackage;
public final class bea {
    public static final bea a;
    public static final bea b;
    public static final bea[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new bea[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static bea valueOf(String str) {
        return (bea) Enum.valueOf(bea.class, str);
    }

    public static bea[] values() {
        return (bea[]) c.clone();
    }
}
