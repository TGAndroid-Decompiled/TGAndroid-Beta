package defpackage;
public final class eqg {
    public static final eqg a;
    public static final eqg[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new eqg[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static eqg[] values() {
        return (eqg[]) b.clone();
    }
}
