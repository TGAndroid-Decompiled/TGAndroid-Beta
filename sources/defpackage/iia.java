package defpackage;
public final class iia {
    public static final iia a;
    public static final iia b;
    public static final iia[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new iia[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static iia valueOf(String str) {
        return (iia) Enum.valueOf(iia.class, str);
    }

    public static iia[] values() {
        return (iia[]) c.clone();
    }
}
