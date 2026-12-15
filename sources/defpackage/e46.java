package defpackage;
public final class e46 {
    public static final e46 a;
    public static final e46 b;
    public static final e46 c;
    public static final e46 d;
    public static final e46[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new e46[]{r0, r1, r3, r5};
    }

    public static e46 valueOf(String str) {
        return (e46) Enum.valueOf(e46.class, str);
    }

    public static e46[] values() {
        return (e46[]) e.clone();
    }
}
