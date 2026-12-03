package defpackage;
public final class n16 {
    public static final n16 a;
    public static final n16 b;
    public static final n16 c;
    public static final n16 d;
    public static final n16[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new n16[]{r0, r1, r3, r5};
    }

    public static n16 valueOf(String str) {
        return (n16) Enum.valueOf(n16.class, str);
    }

    public static n16[] values() {
        return (n16[]) e.clone();
    }
}
