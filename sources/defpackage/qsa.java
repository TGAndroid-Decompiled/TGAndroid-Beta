package defpackage;
public final class qsa {
    public static final qsa a;
    public static final qsa b;
    public static final qsa[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new qsa[]{r0, r1};
    }

    public static qsa valueOf(String str) {
        return (qsa) Enum.valueOf(qsa.class, str);
    }

    public static qsa[] values() {
        return (qsa[]) c.clone();
    }
}
