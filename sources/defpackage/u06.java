package defpackage;
public final class u06 {
    public static final u06 a;
    public static final u06 b;
    public static final u06 c;
    public static final u06 d;
    public static final u06[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new u06[]{r0, r1, r3, r5};
    }

    public static u06 valueOf(String str) {
        return (u06) Enum.valueOf(u06.class, str);
    }

    public static u06[] values() {
        return (u06[]) e.clone();
    }
}
