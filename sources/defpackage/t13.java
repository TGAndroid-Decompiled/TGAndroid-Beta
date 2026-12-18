package defpackage;
public final class t13 {
    public static final t13 a;
    public static final t13 b;
    public static final t13[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        Enum r1 = new Enum("LAZY", 1);
        ?? r3 = new Enum("ATOMIC", 2);
        b = r3;
        c = new t13[]{r0, r1, r3, new Enum("UNDISPATCHED", 3)};
    }

    public static t13 valueOf(String str) {
        return (t13) Enum.valueOf(t13.class, str);
    }

    public static t13[] values() {
        return (t13[]) c.clone();
    }
}
