package defpackage;
public final class jhd {
    public static final jhd a;
    public static final jhd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new jhd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static jhd[] values() {
        return (jhd[]) b.clone();
    }
}
