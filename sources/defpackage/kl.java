package defpackage;
public final class kl {
    public static final kl a;
    public static final kl b;
    public static final kl[] c;

    static {
        ?? r0 = new Enum("STARS", 0);
        a = r0;
        ?? r1 = new Enum("TON", 1);
        b = r1;
        c = new kl[]{r0, r1};
    }

    public static kl valueOf(String str) {
        return (kl) Enum.valueOf(kl.class, str);
    }

    public static kl[] values() {
        return (kl[]) c.clone();
    }
}
