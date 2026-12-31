package defpackage;
public final class sxg {
    public static final sxg a;
    public static final sxg[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new sxg[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static sxg[] values() {
        return (sxg[]) b.clone();
    }
}
