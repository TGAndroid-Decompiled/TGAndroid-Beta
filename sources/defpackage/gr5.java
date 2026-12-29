package defpackage;
public final class gr5 {
    public static final gr5 a;
    public static final gr5 b;
    public static final gr5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new gr5[]{r0, r1};
    }

    public static gr5 valueOf(String str) {
        return (gr5) Enum.valueOf(gr5.class, str);
    }

    public static gr5[] values() {
        return (gr5[]) c.clone();
    }
}
