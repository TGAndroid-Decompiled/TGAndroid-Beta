package defpackage;
public final class qvd {
    public static final qvd a;
    public static final qvd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new qvd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static qvd[] values() {
        return (qvd[]) b.clone();
    }
}
