package defpackage;
public final class okd {
    public static final okd a;
    public static final okd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new okd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static okd[] values() {
        return (okd[]) b.clone();
    }
}
