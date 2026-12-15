package defpackage;
public final class o59 {
    public static final o59 a;
    public static final o59[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new o59[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static o59 valueOf(String str) {
        return (o59) Enum.valueOf(o59.class, str);
    }

    public static o59[] values() {
        return (o59[]) b.clone();
    }
}
