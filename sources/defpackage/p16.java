package defpackage;
public final class p16 {
    public static final p16 a;
    public static final p16 b;
    public static final p16 c;
    public static final p16 d;
    public static final p16[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new p16[]{r0, r1, r3, r5};
    }

    public static p16 valueOf(String str) {
        return (p16) Enum.valueOf(p16.class, str);
    }

    public static p16[] values() {
        return (p16[]) e.clone();
    }
}
