package defpackage;
public final class oia {
    public static final oia a;
    public static final oia b;
    public static final oia[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new oia[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static oia valueOf(String str) {
        return (oia) Enum.valueOf(oia.class, str);
    }

    public static oia[] values() {
        return (oia[]) c.clone();
    }
}
