package defpackage;
public final class sy8 {
    public static final sy8 a;
    public static final sy8[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new sy8[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static sy8 valueOf(String str) {
        return (sy8) Enum.valueOf(sy8.class, str);
    }

    public static sy8[] values() {
        return (sy8[]) b.clone();
    }
}
