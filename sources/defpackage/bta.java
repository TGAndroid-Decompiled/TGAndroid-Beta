package defpackage;
public final class bta {
    public static final bta a;
    public static final bta b;
    public static final bta[] c;

    static {
        ?? r0 = new Enum("ICON", 0);
        a = r0;
        ?? r1 = new Enum("TEXT", 1);
        b = r1;
        c = new bta[]{r0, r1};
    }

    public static bta valueOf(String str) {
        return (bta) Enum.valueOf(bta.class, str);
    }

    public static bta[] values() {
        return (bta[]) c.clone();
    }
}
