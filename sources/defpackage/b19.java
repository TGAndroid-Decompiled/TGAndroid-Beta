package defpackage;
public final class b19 {
    public static final b19 a;
    public static final b19[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new b19[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static b19 valueOf(String str) {
        return (b19) Enum.valueOf(b19.class, str);
    }

    public static b19[] values() {
        return (b19[]) b.clone();
    }
}
