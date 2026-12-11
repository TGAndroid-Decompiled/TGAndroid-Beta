package defpackage;
public final class m49 {
    public static final m49 a;
    public static final m49[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new m49[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static m49 valueOf(String str) {
        return (m49) Enum.valueOf(m49.class, str);
    }

    public static m49[] values() {
        return (m49[]) b.clone();
    }
}
