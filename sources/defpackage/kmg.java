package defpackage;
public final class kmg {
    public static final kmg a;
    public static final kmg[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new kmg[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static kmg[] values() {
        return (kmg[]) b.clone();
    }
}
