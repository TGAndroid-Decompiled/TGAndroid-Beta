package defpackage;
public final class m39 {
    public static final m39 a;
    public static final m39[] b;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        b = new m39[]{r0, new Enum("SIGNED", 1), new Enum("FIXED", 2)};
    }

    public static m39 valueOf(String str) {
        return (m39) Enum.valueOf(m39.class, str);
    }

    public static m39[] values() {
        return (m39[]) b.clone();
    }
}
