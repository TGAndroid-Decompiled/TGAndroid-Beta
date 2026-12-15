package defpackage;
public final class rxd {
    public static final rxd a;
    public static final rxd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new rxd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static rxd[] values() {
        return (rxd[]) b.clone();
    }
}
