package defpackage;
public final class f3b {
    public static final f3b a;
    public static final f3b b;
    public static final f3b[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new f3b[]{r0, r1};
    }

    public static f3b valueOf(String str) {
        return (f3b) Enum.valueOf(f3b.class, str);
    }

    public static f3b[] values() {
        return (f3b[]) c.clone();
    }
}
