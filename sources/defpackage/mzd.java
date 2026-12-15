package defpackage;
public final class mzd {
    public static final mzd a;
    public static final mzd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new mzd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static mzd[] values() {
        return (mzd[]) b.clone();
    }
}
