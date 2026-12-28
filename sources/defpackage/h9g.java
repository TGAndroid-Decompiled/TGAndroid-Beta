package defpackage;
public final class h9g {
    public static final h9g a;
    public static final h9g[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new h9g[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static h9g[] values() {
        return (h9g[]) b.clone();
    }
}
