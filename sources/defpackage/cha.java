package defpackage;
public final class cha {
    public static final cha a;
    public static final cha b;
    public static final cha[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new cha[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static cha valueOf(String str) {
        return (cha) Enum.valueOf(cha.class, str);
    }

    public static cha[] values() {
        return (cha[]) c.clone();
    }
}
