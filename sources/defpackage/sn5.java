package defpackage;
public final class sn5 {
    public static final sn5 a;
    public static final sn5 b;
    public static final sn5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new sn5[]{r0, r1};
    }

    public static sn5 valueOf(String str) {
        return (sn5) Enum.valueOf(sn5.class, str);
    }

    public static sn5[] values() {
        return (sn5[]) c.clone();
    }
}
