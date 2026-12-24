package defpackage;
public final class ola {
    public static final ola a;
    public static final ola b;
    public static final ola[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new ola[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static ola valueOf(String str) {
        return (ola) Enum.valueOf(ola.class, str);
    }

    public static ola[] values() {
        return (ola[]) c.clone();
    }
}
