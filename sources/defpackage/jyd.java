package defpackage;
public final class jyd {
    public static final jyd a;
    public static final jyd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new jyd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static jyd[] values() {
        return (jyd[]) b.clone();
    }
}
