package defpackage;
public final class n2b {
    public static final n2b a;
    public static final n2b b;
    public static final n2b[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new n2b[]{r0, r1};
    }

    public static n2b valueOf(String str) {
        return (n2b) Enum.valueOf(n2b.class, str);
    }

    public static n2b[] values() {
        return (n2b[]) c.clone();
    }
}
