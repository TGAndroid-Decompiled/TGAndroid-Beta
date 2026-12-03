package defpackage;
public final class nvd {
    public static final nvd a;
    public static final nvd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new nvd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static nvd[] values() {
        return (nvd[]) b.clone();
    }
}
