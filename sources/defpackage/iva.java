package defpackage;
public final class iva {
    public static final iva a;
    public static final iva b;
    public static final iva[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new iva[]{r0, r1};
    }

    public static iva valueOf(String str) {
        return (iva) Enum.valueOf(iva.class, str);
    }

    public static iva[] values() {
        return (iva[]) c.clone();
    }
}
