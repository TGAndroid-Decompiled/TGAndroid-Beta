package defpackage;
public final class v69 {
    public static final v69 a;
    public static final v69[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new v69[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static v69 valueOf(String str) {
        return (v69) Enum.valueOf(v69.class, str);
    }

    public static v69[] values() {
        return (v69[]) b.clone();
    }
}
