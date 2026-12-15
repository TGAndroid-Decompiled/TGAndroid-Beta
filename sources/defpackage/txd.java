package defpackage;
public final class txd {
    public static final txd a;
    public static final txd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new txd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static txd[] values() {
        return (txd[]) b.clone();
    }
}
