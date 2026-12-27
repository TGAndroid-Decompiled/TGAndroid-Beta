package defpackage;
public final class la6 {
    public static final la6 a;
    public static final la6 b;
    public static final la6 c;
    public static final la6 d;
    public static final la6[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new la6[]{r0, r1, r3, r5};
    }

    public static la6 valueOf(String str) {
        return (la6) Enum.valueOf(la6.class, str);
    }

    public static la6[] values() {
        return (la6[]) e.clone();
    }
}
