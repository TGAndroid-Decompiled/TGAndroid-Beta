package defpackage;
public final class bz8 {
    public static final bz8 a;
    public static final bz8[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new bz8[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static bz8 valueOf(String str) {
        return (bz8) Enum.valueOf(bz8.class, str);
    }

    public static bz8[] values() {
        return (bz8[]) b.clone();
    }
}
