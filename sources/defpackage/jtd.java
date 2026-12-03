package defpackage;
public final class jtd {
    public static final jtd a;
    public static final jtd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new jtd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static jtd[] values() {
        return (jtd[]) b.clone();
    }
}
