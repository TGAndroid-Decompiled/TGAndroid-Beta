package defpackage;
public final class o03 {
    public static final o03 a;
    public static final o03 b;
    public static final o03[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        Enum r1 = new Enum("LAZY", 1);
        ?? r3 = new Enum("ATOMIC", 2);
        b = r3;
        c = new o03[]{r0, r1, r3, new Enum("UNDISPATCHED", 3)};
    }

    public static o03 valueOf(String str) {
        return (o03) Enum.valueOf(o03.class, str);
    }

    public static o03[] values() {
        return (o03[]) c.clone();
    }
}
