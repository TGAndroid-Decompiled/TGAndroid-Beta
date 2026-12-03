package defpackage;
public final class v19 {
    public static final v19 a;
    public static final v19[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new v19[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static v19 valueOf(String str) {
        return (v19) Enum.valueOf(v19.class, str);
    }

    public static v19[] values() {
        return (v19[]) b.clone();
    }
}
