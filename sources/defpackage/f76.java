package defpackage;
public final class f76 {
    private static final f76[] $VALUES;
    public static final d76 Companion;
    public static final f76 ON_ANY;
    public static final f76 ON_CREATE;
    public static final f76 ON_DESTROY;
    public static final f76 ON_PAUSE;
    public static final f76 ON_RESUME;
    public static final f76 ON_START;
    public static final f76 ON_STOP;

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
        $VALUES = new f76[]{r0, r1, r3, r5, r7, r9, r11};
        Companion = new Object();
    }

    public static f76 valueOf(String str) {
        return (f76) Enum.valueOf(f76.class, str);
    }

    public static f76[] values() {
        return (f76[]) $VALUES.clone();
    }

    public final g76 a() {
        switch (e76.a[ordinal()]) {
            case 1:
            case 2:
                return g76.c;
            case 3:
            case 4:
                return g76.d;
            case 5:
                return g76.e;
            case 6:
                return g76.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
