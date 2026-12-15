package defpackage;
public final class vnd {
    public static final vnd a;
    public static final vnd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new vnd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static vnd[] values() {
        return (vnd[]) b.clone();
    }
}
