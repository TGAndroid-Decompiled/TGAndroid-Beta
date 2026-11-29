package defpackage;
public final class lm5 {
    public static final lm5 a;
    public static final lm5 b;
    public static final lm5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new lm5[]{r0, r1};
    }

    public static lm5 valueOf(String str) {
        return (lm5) Enum.valueOf(lm5.class, str);
    }

    public static lm5[] values() {
        return (lm5[]) c.clone();
    }
}
