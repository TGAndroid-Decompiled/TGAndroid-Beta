package defpackage;
public final class b66 {
    private static final b66[] $VALUES;
    public static final z56 Companion;
    public static final b66 ON_ANY;
    public static final b66 ON_CREATE;
    public static final b66 ON_DESTROY;
    public static final b66 ON_PAUSE;
    public static final b66 ON_RESUME;
    public static final b66 ON_START;
    public static final b66 ON_STOP;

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
        $VALUES = new b66[]{r0, r1, r3, r5, r7, r9, r11};
        Companion = new Object();
    }

    public static b66 valueOf(String str) {
        return (b66) Enum.valueOf(b66.class, str);
    }

    public static b66[] values() {
        return (b66[]) $VALUES.clone();
    }

    public final c66 a() {
        switch (a66.a[ordinal()]) {
            case 1:
            case 2:
                return c66.c;
            case 3:
            case 4:
                return c66.d;
            case 5:
                return c66.e;
            case 6:
                return c66.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
