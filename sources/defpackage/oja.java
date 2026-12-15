package defpackage;
public final class oja {
    public static final oja a;
    public static final oja b;
    public static final oja[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new oja[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static oja valueOf(String str) {
        return (oja) Enum.valueOf(oja.class, str);
    }

    public static oja[] values() {
        return (oja[]) c.clone();
    }
}
