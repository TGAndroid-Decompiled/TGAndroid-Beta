package defpackage;
public final class rja {
    public static final rja a;
    public static final rja b;
    public static final rja[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new rja[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static rja valueOf(String str) {
        return (rja) Enum.valueOf(rja.class, str);
    }

    public static rja[] values() {
        return (rja[]) c.clone();
    }
}
