package defpackage;
public final class ufa {
    public static final ufa a;
    public static final ufa b;
    public static final ufa[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new ufa[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static ufa valueOf(String str) {
        return (ufa) Enum.valueOf(ufa.class, str);
    }

    public static ufa[] values() {
        return (ufa[]) c.clone();
    }
}
