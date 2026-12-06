package defpackage;
public final class nha {
    public static final nha a;
    public static final nha b;
    public static final nha[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new nha[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static nha valueOf(String str) {
        return (nha) Enum.valueOf(nha.class, str);
    }

    public static nha[] values() {
        return (nha[]) c.clone();
    }
}
