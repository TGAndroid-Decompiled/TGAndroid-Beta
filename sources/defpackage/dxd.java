package defpackage;
public final class dxd {
    public static final dxd a;
    public static final dxd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new dxd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static dxd[] values() {
        return (dxd[]) b.clone();
    }
}
