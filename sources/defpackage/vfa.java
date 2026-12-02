package defpackage;
public final class vfa {
    public static final vfa a;
    public static final vfa b;
    public static final vfa[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new vfa[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static vfa valueOf(String str) {
        return (vfa) Enum.valueOf(vfa.class, str);
    }

    public static vfa[] values() {
        return (vfa[]) c.clone();
    }
}
