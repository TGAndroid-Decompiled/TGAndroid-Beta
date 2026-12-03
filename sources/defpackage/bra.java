package defpackage;
public final class bra {
    public static final bra a;
    public static final bra b;
    public static final bra[] c;

    static {
        ?? r0 = new Enum("ICON", 0);
        a = r0;
        ?? r1 = new Enum("TEXT", 1);
        b = r1;
        c = new bra[]{r0, r1};
    }

    public static bra valueOf(String str) {
        return (bra) Enum.valueOf(bra.class, str);
    }

    public static bra[] values() {
        return (bra[]) c.clone();
    }
}
