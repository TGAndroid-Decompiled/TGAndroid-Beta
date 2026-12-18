package defpackage;
public final class kk {
    public static final kk a;
    public static final kk b;
    public static final kk[] c;

    static {
        ?? r0 = new Enum("STARS", 0);
        a = r0;
        ?? r1 = new Enum("TON", 1);
        b = r1;
        c = new kk[]{r0, r1};
    }

    public static kk valueOf(String str) {
        return (kk) Enum.valueOf(kk.class, str);
    }

    public static kk[] values() {
        return (kk[]) c.clone();
    }
}
