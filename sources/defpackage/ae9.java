package defpackage;
public final class ae9 {
    public static final ae9 a;
    public static final ae9[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new ae9[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static ae9 valueOf(String str) {
        return (ae9) Enum.valueOf(ae9.class, str);
    }

    public static ae9[] values() {
        return (ae9[]) b.clone();
    }
}
