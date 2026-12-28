package defpackage;
public final class jra {
    public static final jra a;
    public static final jra b;
    public static final jra[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new jra[]{r0, r1};
    }

    public static jra valueOf(String str) {
        return (jra) Enum.valueOf(jra.class, str);
    }

    public static jra[] values() {
        return (jra[]) c.clone();
    }
}
