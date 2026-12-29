package defpackage;
public final class ika {
    public static final ika a;
    public static final ika b;
    public static final ika[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new ika[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static ika valueOf(String str) {
        return (ika) Enum.valueOf(ika.class, str);
    }

    public static ika[] values() {
        return (ika[]) c.clone();
    }
}
