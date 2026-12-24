package defpackage;
public final class vce {
    public static final vce a;
    public static final vce[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new vce[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static vce[] values() {
        return (vce[]) b.clone();
    }
}
