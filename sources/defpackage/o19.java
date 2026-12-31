package defpackage;
public final class o19 {
    public static final o19 a;
    public static final o19[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new o19[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static o19 valueOf(String str) {
        return (o19) Enum.valueOf(o19.class, str);
    }

    public static o19[] values() {
        return (o19[]) b.clone();
    }
}
