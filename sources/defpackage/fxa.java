package defpackage;
public final class fxa {
    public static final fxa a;
    public static final fxa b;
    public static final fxa[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new fxa[]{r0, r1};
    }

    public static fxa valueOf(String str) {
        return (fxa) Enum.valueOf(fxa.class, str);
    }

    public static fxa[] values() {
        return (fxa[]) c.clone();
    }
}
