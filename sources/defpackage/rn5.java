package defpackage;
public final class rn5 {
    public static final rn5 a;
    public static final rn5 b;
    public static final rn5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new rn5[]{r0, r1};
    }

    public static rn5 valueOf(String str) {
        return (rn5) Enum.valueOf(rn5.class, str);
    }

    public static rn5[] values() {
        return (rn5[]) c.clone();
    }
}
