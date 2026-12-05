package defpackage;
public final class uz2 {
    public static final uz2 a;
    public static final uz2 b;
    public static final uz2[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        Enum r1 = new Enum("LAZY", 1);
        ?? r3 = new Enum("ATOMIC", 2);
        b = r3;
        c = new uz2[]{r0, r1, r3, new Enum("UNDISPATCHED", 3)};
    }

    public static uz2 valueOf(String str) {
        return (uz2) Enum.valueOf(uz2.class, str);
    }

    public static uz2[] values() {
        return (uz2[]) c.clone();
    }
}
