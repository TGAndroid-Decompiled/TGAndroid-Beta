package defpackage;
public final class g1e {
    public static final g1e a;
    public static final g1e[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new g1e[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static g1e[] values() {
        return (g1e[]) b.clone();
    }
}
