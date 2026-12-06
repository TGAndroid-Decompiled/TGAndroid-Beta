package defpackage;
public final class ap5 {
    public static final ap5 a;
    public static final ap5 b;
    public static final ap5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new ap5[]{r0, r1};
    }

    public static ap5 valueOf(String str) {
        return (ap5) Enum.valueOf(ap5.class, str);
    }

    public static ap5[] values() {
        return (ap5[]) c.clone();
    }
}
