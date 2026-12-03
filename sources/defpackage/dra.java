package defpackage;
public final class dra {
    public static final dra a;
    public static final dra b;
    public static final dra[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new dra[]{r0, r1};
    }

    public static dra valueOf(String str) {
        return (dra) Enum.valueOf(dra.class, str);
    }

    public static dra[] values() {
        return (dra[]) c.clone();
    }
}
