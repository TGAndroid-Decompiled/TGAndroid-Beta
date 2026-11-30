package defpackage;
public final class grd {
    public static final grd a;
    public static final grd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new grd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static grd[] values() {
        return (grd[]) b.clone();
    }
}
