package defpackage;
public final class s46 {
    public static final s46 a;
    public static final s46 b;
    public static final s46 c;
    public static final s46 d;
    public static final s46[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new s46[]{r0, r1, r3, r5};
    }

    public static s46 valueOf(String str) {
        return (s46) Enum.valueOf(s46.class, str);
    }

    public static s46[] values() {
        return (s46[]) e.clone();
    }
}
