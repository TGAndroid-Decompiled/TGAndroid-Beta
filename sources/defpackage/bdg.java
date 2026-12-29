package defpackage;
public final class bdg {
    public static final bdg a;
    public static final bdg[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new bdg[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static bdg[] values() {
        return (bdg[]) b.clone();
    }
}
