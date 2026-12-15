package defpackage;
public final class cua {
    public static final cua a;
    public static final cua b;
    public static final cua[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new cua[]{r0, r1};
    }

    public static cua valueOf(String str) {
        return (cua) Enum.valueOf(cua.class, str);
    }

    public static cua[] values() {
        return (cua[]) c.clone();
    }
}
