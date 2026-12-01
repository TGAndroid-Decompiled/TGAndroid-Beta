package defpackage;
public final class gsd {
    public static final gsd a;
    public static final gsd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new gsd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static gsd[] values() {
        return (gsd[]) b.clone();
    }
}
