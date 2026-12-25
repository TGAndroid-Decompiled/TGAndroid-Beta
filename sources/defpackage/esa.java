package defpackage;
public final class esa {
    public static final esa a;
    public static final esa b;
    public static final esa[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new esa[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static esa valueOf(String str) {
        return (esa) Enum.valueOf(esa.class, str);
    }

    public static esa[] values() {
        return (esa[]) c.clone();
    }
}
