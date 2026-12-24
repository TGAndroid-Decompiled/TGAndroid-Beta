package defpackage;
public final class tzd {
    public static final tzd a;
    public static final tzd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new tzd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static tzd[] values() {
        return (tzd[]) b.clone();
    }
}
