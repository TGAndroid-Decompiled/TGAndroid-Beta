package defpackage;
public final class f46 {
    public static final f46 a;
    public static final f46 b;
    public static final f46 c;
    public static final f46 d;
    public static final f46[] e;

    static {
        ?? r0 = new Enum("STATE_FULLY_HIDDEN", 0);
        a = r0;
        ?? r1 = new Enum("STATE_ANIMATING_TO_FULLY_HIDDEN", 1);
        b = r1;
        ?? r3 = new Enum("STATE_ANIMATING_TO_FULLY_VISIBLE", 2);
        c = r3;
        ?? r5 = new Enum("STATE_FULLY_VISIBLE", 3);
        d = r5;
        e = new f46[]{r0, r1, r3, r5};
    }

    public static f46 valueOf(String str) {
        return (f46) Enum.valueOf(f46.class, str);
    }

    public static f46[] values() {
        return (f46[]) e.clone();
    }
}
