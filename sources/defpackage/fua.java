package defpackage;
public final class fua {
    public static final fua a;
    public static final fua b;
    public static final fua[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new fua[]{r0, r1};
    }

    public static fua valueOf(String str) {
        return (fua) Enum.valueOf(fua.class, str);
    }

    public static fua[] values() {
        return (fua[]) c.clone();
    }
}
