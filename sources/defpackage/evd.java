package defpackage;
public final class evd {
    public static final evd a;
    public static final evd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new evd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static evd[] values() {
        return (evd[]) b.clone();
    }
}
