package defpackage;
public final class ggd {
    public static final ggd a;
    public static final ggd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new ggd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static ggd[] values() {
        return (ggd[]) b.clone();
    }
}
