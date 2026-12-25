package defpackage;
public final class ag6 {
    private static final ag6[] $VALUES;
    public static final yf6 Companion;
    public static final ag6 ON_ANY;
    public static final ag6 ON_CREATE;
    public static final ag6 ON_DESTROY;
    public static final ag6 ON_PAUSE;
    public static final ag6 ON_RESUME;
    public static final ag6 ON_START;
    public static final ag6 ON_STOP;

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
        $VALUES = new ag6[]{r0, r1, r3, r5, r7, r9, r11};
        Companion = new Object();
    }

    public static ag6 valueOf(String str) {
        return (ag6) Enum.valueOf(ag6.class, str);
    }

    public static ag6[] values() {
        return (ag6[]) $VALUES.clone();
    }

    public final bg6 a() {
        switch (zf6.a[ordinal()]) {
            case 1:
            case 2:
                return bg6.c;
            case 3:
            case 4:
                return bg6.d;
            case 5:
                return bg6.e;
            case 6:
                return bg6.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
