package defpackage;
public final class fta {
    public static final fta a;
    public static final fta b;
    public static final fta[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new fta[]{r0, r1};
    }

    public static fta valueOf(String str) {
        return (fta) Enum.valueOf(fta.class, str);
    }

    public static fta[] values() {
        return (fta[]) c.clone();
    }
}
