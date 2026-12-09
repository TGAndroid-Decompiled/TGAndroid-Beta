package defpackage;
public final class e03 {
    public static final e03 a;
    public static final e03 b;
    public static final e03[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        Enum r1 = new Enum("LAZY", 1);
        ?? r3 = new Enum("ATOMIC", 2);
        b = r3;
        c = new e03[]{r0, r1, r3, new Enum("UNDISPATCHED", 3)};
    }

    public static e03 valueOf(String str) {
        return (e03) Enum.valueOf(e03.class, str);
    }

    public static e03[] values() {
        return (e03[]) c.clone();
    }
}
