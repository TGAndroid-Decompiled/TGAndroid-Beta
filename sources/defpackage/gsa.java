package defpackage;
public final class gsa {
    public static final gsa a;
    public static final gsa b;
    public static final gsa[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new gsa[]{r0, r1};
    }

    public static gsa valueOf(String str) {
        return (gsa) Enum.valueOf(gsa.class, str);
    }

    public static gsa[] values() {
        return (gsa[]) c.clone();
    }
}
