package defpackage;
public final class ty5 {
    public static final ty5 a;
    public static final ty5 b;
    public static final ty5 c;
    public static final ty5 d;
    public static final ty5[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new ty5[]{r0, r1, r3, r5};
    }

    public static ty5 valueOf(String str) {
        return (ty5) Enum.valueOf(ty5.class, str);
    }

    public static ty5[] values() {
        return (ty5[]) e.clone();
    }
}
