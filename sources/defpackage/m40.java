package defpackage;
public final class m40 {
    public static final m40 a;
    public static final m40 b;
    public static final m40[] c;

    static {
        ?? r0 = new Enum("DISABLED", 0);
        a = r0;
        ?? r1 = new Enum("RNNOISE", 1);
        b = r1;
        c = new m40[]{r0, r1};
    }

    public static m40 valueOf(String str) {
        return (m40) Enum.valueOf(m40.class, str);
    }

    public static m40[] values() {
        return (m40[]) c.clone();
    }
}
