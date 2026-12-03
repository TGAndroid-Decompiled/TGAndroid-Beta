package defpackage;
public final class mjd {
    public static final mjd a;
    public static final mjd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new mjd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static mjd[] values() {
        return (mjd[]) b.clone();
    }
}
