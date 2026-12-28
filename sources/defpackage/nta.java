package defpackage;
public final class nta {
    public static final nta a;
    public static final nta b;
    public static final nta[] c;

    static {
        ?? r0 = new Enum("ICON", 0);
        a = r0;
        ?? r1 = new Enum("TEXT", 1);
        b = r1;
        c = new nta[]{r0, r1};
    }

    public static nta valueOf(String str) {
        return (nta) Enum.valueOf(nta.class, str);
    }

    public static nta[] values() {
        return (nta[]) c.clone();
    }
}
