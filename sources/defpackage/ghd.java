package defpackage;
public final class ghd {
    public static final ghd a;
    public static final ghd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new ghd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static ghd[] values() {
        return (ghd[]) b.clone();
    }
}
