package defpackage;
public final class e16 {
    public static final e16 a;
    public static final e16 b;
    public static final e16 c;
    public static final e16 d;
    public static final e16[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new e16[]{r0, r1, r3, r5};
    }

    public static e16 valueOf(String str) {
        return (e16) Enum.valueOf(e16.class, str);
    }

    public static e16[] values() {
        return (e16[]) e.clone();
    }
}
