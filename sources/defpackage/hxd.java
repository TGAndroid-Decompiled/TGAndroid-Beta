package defpackage;
public final class hxd {
    public static final hxd a;
    public static final hxd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new hxd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static hxd[] values() {
        return (hxd[]) b.clone();
    }
}
