package defpackage;
public final class gfa {
    public static final gfa a;
    public static final gfa b;
    public static final gfa[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new gfa[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static gfa valueOf(String str) {
        return (gfa) Enum.valueOf(gfa.class, str);
    }

    public static gfa[] values() {
        return (gfa[]) c.clone();
    }
}
