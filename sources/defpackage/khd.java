package defpackage;
public final class khd {
    public static final khd a;
    public static final khd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new khd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static khd[] values() {
        return (khd[]) b.clone();
    }
}
