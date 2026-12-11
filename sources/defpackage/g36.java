package defpackage;
public final class g36 {
    public static final g36 a;
    public static final g36 b;
    public static final g36 c;
    public static final g36 d;
    public static final g36[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new g36[]{r0, r1, r3, r5};
    }

    public static g36 valueOf(String str) {
        return (g36) Enum.valueOf(g36.class, str);
    }

    public static g36[] values() {
        return (g36[]) e.clone();
    }
}
