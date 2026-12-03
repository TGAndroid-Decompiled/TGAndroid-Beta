package defpackage;
public final class iqa {
    public static final iqa a;
    public static final iqa b;
    public static final iqa[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new iqa[]{r0, r1};
    }

    public static iqa valueOf(String str) {
        return (iqa) Enum.valueOf(iqa.class, str);
    }

    public static iqa[] values() {
        return (iqa[]) c.clone();
    }
}
