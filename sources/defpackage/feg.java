package defpackage;
public final class feg {
    public static final feg a;
    public static final feg[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new feg[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static feg[] values() {
        return (feg[]) b.clone();
    }
}
