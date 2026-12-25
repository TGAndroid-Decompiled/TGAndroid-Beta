package defpackage;
public final class qa6 {
    public static final qa6 a;
    public static final qa6 b;
    public static final qa6 c;
    public static final qa6 d;
    public static final qa6[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new qa6[]{r0, r1, r3, r5};
    }

    public static qa6 valueOf(String str) {
        return (qa6) Enum.valueOf(qa6.class, str);
    }

    public static qa6[] values() {
        return (qa6[]) e.clone();
    }
}
