package defpackage;
public final class hma {
    public static final hma a;
    public static final hma b;
    public static final hma[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new hma[]{r0, r1};
    }

    public static hma valueOf(String str) {
        return (hma) Enum.valueOf(hma.class, str);
    }

    public static hma[] values() {
        return (hma[]) c.clone();
    }
}
