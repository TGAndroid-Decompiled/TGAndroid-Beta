package defpackage;
public final class njd {
    public static final njd a;
    public static final njd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new njd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static njd[] values() {
        return (njd[]) b.clone();
    }
}
