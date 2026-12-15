package defpackage;
public final class tmd {
    public static final tmd a;
    public static final tmd[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new tmd[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static tmd[] values() {
        return (tmd[]) b.clone();
    }
}
