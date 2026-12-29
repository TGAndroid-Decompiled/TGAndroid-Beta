package defpackage;
public final class cta {
    public static final cta a;
    public static final cta b;
    public static final cta[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new cta[]{r0, r1};
    }

    public static cta valueOf(String str) {
        return (cta) Enum.valueOf(cta.class, str);
    }

    public static cta[] values() {
        return (cta[]) c.clone();
    }
}
