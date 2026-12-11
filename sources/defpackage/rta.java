package defpackage;
public final class rta {
    public static final rta a;
    public static final rta b;
    public static final rta[] c;

    static {
        ?? r0 = new Enum("ICON", 0);
        a = r0;
        ?? r1 = new Enum("TEXT", 1);
        b = r1;
        c = new rta[]{r0, r1};
    }

    public static rta valueOf(String str) {
        return (rta) Enum.valueOf(rta.class, str);
    }

    public static rta[] values() {
        return (rta[]) c.clone();
    }
}
