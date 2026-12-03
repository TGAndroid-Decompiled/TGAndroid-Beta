package defpackage;
public final class cra {
    public static final cra a;
    public static final cra b;
    public static final cra[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new cra[]{r0, r1};
    }

    public static cra valueOf(String str) {
        return (cra) Enum.valueOf(cra.class, str);
    }

    public static cra[] values() {
        return (cra[]) c.clone();
    }
}
