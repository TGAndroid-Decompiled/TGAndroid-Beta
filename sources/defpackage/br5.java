package defpackage;
public final class br5 {
    public static final br5 a;
    public static final br5 b;
    public static final br5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new br5[]{r0, r1};
    }

    public static br5 valueOf(String str) {
        return (br5) Enum.valueOf(br5.class, str);
    }

    public static br5[] values() {
        return (br5[]) c.clone();
    }
}
