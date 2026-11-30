package defpackage;
public final class opd {
    public static final opd a;
    public static final opd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new opd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static opd[] values() {
        return (opd[]) b.clone();
    }
}
