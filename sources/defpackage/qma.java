package defpackage;
public final class qma {
    public static final qma a;
    public static final qma b;
    public static final qma[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new qma[]{r0, r1};
    }

    public static qma valueOf(String str) {
        return (qma) Enum.valueOf(qma.class, str);
    }

    public static qma[] values() {
        return (qma[]) c.clone();
    }
}
