package defpackage;
public final class er5 {
    public static final er5 a;
    public static final er5 b;
    public static final er5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new er5[]{r0, r1};
    }

    public static er5 valueOf(String str) {
        return (er5) Enum.valueOf(er5.class, str);
    }

    public static er5[] values() {
        return (er5[]) c.clone();
    }
}
