package defpackage;
public final class q96 {
    private static final q96[] $VALUES;
    public static final o96 Companion;
    public static final q96 ON_ANY;
    public static final q96 ON_CREATE;
    public static final q96 ON_DESTROY;
    public static final q96 ON_PAUSE;
    public static final q96 ON_RESUME;
    public static final q96 ON_START;
    public static final q96 ON_STOP;

    static {
        ?? r0 = new Enum("ON_CREATE", 0);
        ON_CREATE = r0;
        ?? r1 = new Enum("ON_START", 1);
        ON_START = r1;
        ?? r3 = new Enum("ON_RESUME", 2);
        ON_RESUME = r3;
        ?? r5 = new Enum("ON_PAUSE", 3);
        ON_PAUSE = r5;
        ?? r7 = new Enum("ON_STOP", 4);
        ON_STOP = r7;
        ?? r9 = new Enum("ON_DESTROY", 5);
        ON_DESTROY = r9;
        ?? r11 = new Enum("ON_ANY", 6);
        ON_ANY = r11;
        $VALUES = new q96[]{r0, r1, r3, r5, r7, r9, r11};
        Companion = new Object();
    }

    public static q96 valueOf(String str) {
        return (q96) Enum.valueOf(q96.class, str);
    }

    public static q96[] values() {
        return (q96[]) $VALUES.clone();
    }

    public final r96 a() {
        switch (p96.a[ordinal()]) {
            case 1:
            case 2:
                return r96.c;
            case 3:
            case 4:
                return r96.d;
            case 5:
                return r96.e;
            case 6:
                return r96.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
