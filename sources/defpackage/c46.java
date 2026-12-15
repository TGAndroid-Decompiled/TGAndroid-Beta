package defpackage;
public final class c46 {
    public static final c46 a;
    public static final c46 b;
    public static final c46 c;
    public static final c46 d;
    public static final c46[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new c46[]{r0, r1, r3, r5};
    }

    public static c46 valueOf(String str) {
        return (c46) Enum.valueOf(c46.class, str);
    }

    public static c46[] values() {
        return (c46[]) e.clone();
    }
}
