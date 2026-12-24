package defpackage;
public final class ee9 {
    public static final ee9 a;
    public static final ee9[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new ee9[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static ee9 valueOf(String str) {
        return (ee9) Enum.valueOf(ee9.class, str);
    }

    public static ee9[] values() {
        return (ee9[]) b.clone();
    }
}
