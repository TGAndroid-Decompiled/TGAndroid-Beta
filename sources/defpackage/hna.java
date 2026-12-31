package defpackage;
public final class hna {
    public static final hna a;
    public static final hna b;
    public static final hna[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new hna[]{r0, r1};
    }

    public static hna valueOf(String str) {
        return (hna) Enum.valueOf(hna.class, str);
    }

    public static hna[] values() {
        return (hna[]) c.clone();
    }
}
