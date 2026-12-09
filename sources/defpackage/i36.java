package defpackage;
public final class i36 {
    public static final i36 a;
    public static final i36 b;
    public static final i36 c;
    public static final i36 d;
    public static final i36[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new i36[]{r0, r1, r3, r5};
    }

    public static i36 valueOf(String str) {
        return (i36) Enum.valueOf(i36.class, str);
    }

    public static i36[] values() {
        return (i36[]) e.clone();
    }
}
