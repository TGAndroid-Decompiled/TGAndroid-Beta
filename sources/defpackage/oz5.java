package defpackage;
public final class oz5 {
    public static final oz5 a;
    public static final oz5 b;
    public static final oz5 c;
    public static final oz5 d;
    public static final oz5[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new oz5[]{r0, r1, r3, r5};
    }

    public static oz5 valueOf(String str) {
        return (oz5) Enum.valueOf(oz5.class, str);
    }

    public static oz5[] values() {
        return (oz5[]) e.clone();
    }
}
