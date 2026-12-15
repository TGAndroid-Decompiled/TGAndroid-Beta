package defpackage;
public final class a0e {
    public static final a0e a;
    public static final a0e[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new a0e[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static a0e[] values() {
        return (a0e[]) b.clone();
    }
}
