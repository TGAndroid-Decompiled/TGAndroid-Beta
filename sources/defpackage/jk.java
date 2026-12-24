package defpackage;
public final class jk {
    public static final jk a;
    public static final jk b;
    public static final jk[] c;

    static {
        ?? r0 = new Enum("STARS", 0);
        a = r0;
        ?? r1 = new Enum("TON", 1);
        b = r1;
        c = new jk[]{r0, r1};
    }

    public static jk valueOf(String str) {
        return (jk) Enum.valueOf(jk.class, str);
    }

    public static jk[] values() {
        return (jk[]) c.clone();
    }
}
