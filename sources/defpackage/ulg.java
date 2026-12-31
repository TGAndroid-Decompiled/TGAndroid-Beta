package defpackage;
public final class ulg {
    public static final ulg a;
    public static final ulg[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new ulg[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static ulg[] values() {
        return (ulg[]) b.clone();
    }
}
