package defpackage;
public final class b03 {
    public static final b03 a;
    public static final b03 b;
    public static final b03[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        Enum r1 = new Enum("LAZY", 1);
        ?? r3 = new Enum("ATOMIC", 2);
        b = r3;
        c = new b03[]{r0, r1, r3, new Enum("UNDISPATCHED", 3)};
    }

    public static b03 valueOf(String str) {
        return (b03) Enum.valueOf(b03.class, str);
    }

    public static b03[] values() {
        return (b03[]) c.clone();
    }
}
