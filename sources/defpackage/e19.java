package defpackage;
public final class e19 {
    public static final e19 a;
    public static final e19[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new e19[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static e19 valueOf(String str) {
        return (e19) Enum.valueOf(e19.class, str);
    }

    public static e19[] values() {
        return (e19[]) b.clone();
    }
}
