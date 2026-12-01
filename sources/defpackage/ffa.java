package defpackage;
public final class ffa {
    public static final ffa a;
    public static final ffa b;
    public static final ffa[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new ffa[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static ffa valueOf(String str) {
        return (ffa) Enum.valueOf(ffa.class, str);
    }

    public static ffa[] values() {
        return (ffa[]) c.clone();
    }
}
