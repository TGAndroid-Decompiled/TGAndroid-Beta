package defpackage;
public final class v23 {
    public static final v23 a;
    public static final v23 b;
    public static final v23[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        Enum r1 = new Enum("LAZY", 1);
        ?? r3 = new Enum("ATOMIC", 2);
        b = r3;
        c = new v23[]{r0, r1, r3, new Enum("UNDISPATCHED", 3)};
    }

    public static v23 valueOf(String str) {
        return (v23) Enum.valueOf(v23.class, str);
    }

    public static v23[] values() {
        return (v23[]) c.clone();
    }
}
