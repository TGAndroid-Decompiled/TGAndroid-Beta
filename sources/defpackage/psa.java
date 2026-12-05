package defpackage;
public final class psa {
    public static final psa a;
    public static final psa b;
    public static final psa[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new psa[]{r0, r1};
    }

    public static psa valueOf(String str) {
        return (psa) Enum.valueOf(psa.class, str);
    }

    public static psa[] values() {
        return (psa[]) c.clone();
    }
}
