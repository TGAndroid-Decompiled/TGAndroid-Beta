package defpackage;
public final class o46 {
    public static final o46 a;
    public static final o46 b;
    public static final o46 c;
    public static final o46 d;
    public static final o46[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new o46[]{r0, r1, r3, r5};
    }

    public static o46 valueOf(String str) {
        return (o46) Enum.valueOf(o46.class, str);
    }

    public static o46[] values() {
        return (o46[]) e.clone();
    }
}
