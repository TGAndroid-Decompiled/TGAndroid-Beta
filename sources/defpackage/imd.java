package defpackage;
public final class imd {
    public static final imd a;
    public static final imd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new imd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static imd[] values() {
        return (imd[]) b.clone();
    }
}
