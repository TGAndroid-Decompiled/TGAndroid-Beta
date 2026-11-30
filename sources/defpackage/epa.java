package defpackage;
public final class epa {
    public static final epa a;
    public static final epa b;
    public static final epa[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new epa[]{r0, r1};
    }

    public static epa valueOf(String str) {
        return (epa) Enum.valueOf(epa.class, str);
    }

    public static epa[] values() {
        return (epa[]) c.clone();
    }
}
