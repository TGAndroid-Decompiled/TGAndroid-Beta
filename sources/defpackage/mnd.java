package defpackage;
public final class mnd {
    public static final mnd a;
    public static final mnd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new mnd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static mnd[] values() {
        return (mnd[]) b.clone();
    }
}
