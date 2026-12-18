package defpackage;
public final class fxd {
    public static final fxd a;
    public static final fxd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new fxd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static fxd[] values() {
        return (fxd[]) b.clone();
    }
}
