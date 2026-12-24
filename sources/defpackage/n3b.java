package defpackage;
public final class n3b {
    public static final n3b a;
    public static final n3b b;
    public static final n3b[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new n3b[]{r0, r1};
    }

    public static n3b valueOf(String str) {
        return (n3b) Enum.valueOf(n3b.class, str);
    }

    public static n3b[] values() {
        return (n3b[]) c.clone();
    }
}
