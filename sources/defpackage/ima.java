package defpackage;
public final class ima {
    public static final ima a;
    public static final ima b;
    public static final ima[] c;

    static {
        ?? r0 = new Enum("GENERAL", 0);
        a = r0;
        ?? r1 = new Enum("FALLBACK", 1);
        b = r1;
        c = new ima[]{r0, r1};
    }

    public static ima valueOf(String str) {
        return (ima) Enum.valueOf(ima.class, str);
    }

    public static ima[] values() {
        return (ima[]) c.clone();
    }
}
