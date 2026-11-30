package defpackage;
public final class vca {
    public static final vca a;
    public static final vca b;
    public static final vca[] c;

    static {
        ?? r0 = new Enum("CRASHLYTICS", 0);
        a = r0;
        ?? r1 = new Enum("PERFORMANCE", 1);
        b = r1;
        c = new vca[]{r0, r1, new Enum("MATT_SAYS_HI", 2)};
    }

    public static vca valueOf(String str) {
        return (vca) Enum.valueOf(vca.class, str);
    }

    public static vca[] values() {
        return (vca[]) c.clone();
    }
}
