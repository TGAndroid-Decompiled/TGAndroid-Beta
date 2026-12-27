package defpackage;
public final class n23 {
    public static final n23 a;
    public static final n23 b;
    public static final n23[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        Enum r1 = new Enum("LAZY", 1);
        ?? r3 = new Enum("ATOMIC", 2);
        b = r3;
        c = new n23[]{r0, r1, r3, new Enum("UNDISPATCHED", 3)};
    }

    public static n23 valueOf(String str) {
        return (n23) Enum.valueOf(n23.class, str);
    }

    public static n23[] values() {
        return (n23[]) c.clone();
    }
}
