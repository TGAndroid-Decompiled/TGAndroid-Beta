package defpackage;
public final class d26 {
    public static final d26 a;
    public static final d26 b;
    public static final d26 c;
    public static final d26 d;
    public static final d26[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new d26[]{r0, r1, r3, r5};
    }

    public static d26 valueOf(String str) {
        return (d26) Enum.valueOf(d26.class, str);
    }

    public static d26[] values() {
        return (d26[]) e.clone();
    }
}
