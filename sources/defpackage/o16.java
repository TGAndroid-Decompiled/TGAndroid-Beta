package defpackage;
public final class o16 {
    public static final o16 a;
    public static final o16 b;
    public static final o16 c;
    public static final o16 d;
    public static final o16[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new o16[]{r0, r1, r3, r5};
    }

    public static o16 valueOf(String str) {
        return (o16) Enum.valueOf(o16.class, str);
    }

    public static o16[] values() {
        return (o16[]) e.clone();
    }
}
