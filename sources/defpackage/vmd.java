package defpackage;
public final class vmd {
    public static final vmd a;
    public static final vmd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new vmd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static vmd[] values() {
        return (vmd[]) b.clone();
    }
}
