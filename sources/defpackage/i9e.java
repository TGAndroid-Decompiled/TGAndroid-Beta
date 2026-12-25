package defpackage;
public final class i9e {
    public static final i9e a;
    public static final i9e[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new i9e[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static i9e[] values() {
        return (i9e[]) b.clone();
    }
}
