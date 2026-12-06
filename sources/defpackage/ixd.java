package defpackage;
public final class ixd {
    public static final ixd a;
    public static final ixd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new ixd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static ixd[] values() {
        return (ixd[]) b.clone();
    }
}
