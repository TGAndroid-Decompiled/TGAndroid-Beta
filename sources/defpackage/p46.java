package defpackage;
public final class p46 {
    public static final p46 a;
    public static final p46 b;
    public static final p46 c;
    public static final p46 d;
    public static final p46[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new p46[]{r0, r1, r3, r5};
    }

    public static p46 valueOf(String str) {
        return (p46) Enum.valueOf(p46.class, str);
    }

    public static p46[] values() {
        return (p46[]) e.clone();
    }
}
