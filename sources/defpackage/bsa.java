package defpackage;
public final class bsa {
    public static final bsa a;
    public static final bsa b;
    public static final bsa[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new bsa[]{r0, r1};
    }

    public static bsa valueOf(String str) {
        return (bsa) Enum.valueOf(bsa.class, str);
    }

    public static bsa[] values() {
        return (bsa[]) c.clone();
    }
}
