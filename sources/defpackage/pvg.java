package defpackage;
public final class pvg {
    public static final pvg a;
    public static final pvg[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new pvg[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static pvg[] values() {
        return (pvg[]) b.clone();
    }
}
