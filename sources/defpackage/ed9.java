package defpackage;
public final class ed9 {
    public static final ed9 a;
    public static final ed9[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new ed9[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static ed9 valueOf(String str) {
        return (ed9) Enum.valueOf(ed9.class, str);
    }

    public static ed9[] values() {
        return (ed9[]) b.clone();
    }
}
