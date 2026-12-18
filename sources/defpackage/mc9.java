package defpackage;
public final class mc9 {
    public static final mc9 a;
    public static final mc9[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new mc9[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static mc9 valueOf(String str) {
        return (mc9) Enum.valueOf(mc9.class, str);
    }

    public static mc9[] values() {
        return (mc9[]) b.clone();
    }
}
