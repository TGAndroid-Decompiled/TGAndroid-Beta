package defpackage;
public final class cfa {
    public static final cfa a;
    public static final cfa b;
    public static final cfa[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new cfa[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static cfa valueOf(String str) {
        return (cfa) Enum.valueOf(cfa.class, str);
    }

    public static cfa[] values() {
        return (cfa[]) c.clone();
    }
}
