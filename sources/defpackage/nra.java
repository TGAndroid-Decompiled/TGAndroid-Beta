package defpackage;
public final class nra {
    public static final nra a;
    public static final nra b;
    public static final nra[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new nra[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static nra valueOf(String str) {
        return (nra) Enum.valueOf(nra.class, str);
    }

    public static nra[] values() {
        return (nra[]) c.clone();
    }
}
