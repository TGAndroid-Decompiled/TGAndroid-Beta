package defpackage;
public final class eta {
    public static final eta a;
    public static final eta b;
    public static final eta[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new eta[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static eta valueOf(String str) {
        return (eta) Enum.valueOf(eta.class, str);
    }

    public static eta[] values() {
        return (eta[]) c.clone();
    }
}
