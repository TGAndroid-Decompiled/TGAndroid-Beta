package defpackage;
public final class o79 {
    public static final o79 a;
    public static final o79[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new o79[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static o79 valueOf(String str) {
        return (o79) Enum.valueOf(o79.class, str);
    }

    public static o79[] values() {
        return (o79[]) b.clone();
    }
}
