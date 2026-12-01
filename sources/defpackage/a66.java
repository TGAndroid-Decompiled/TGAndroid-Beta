package defpackage;
public final class a66 {
    private static final a66[] $VALUES;
    public static final y56 Companion;
    public static final a66 ON_ANY;
    public static final a66 ON_CREATE;
    public static final a66 ON_DESTROY;
    public static final a66 ON_PAUSE;
    public static final a66 ON_RESUME;
    public static final a66 ON_START;
    public static final a66 ON_STOP;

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
        $VALUES = new a66[]{r0, r1, r3, r5, r7, r9, r11};
        Companion = new Object();
    }

    public static a66 valueOf(String str) {
        return (a66) Enum.valueOf(a66.class, str);
    }

    public static a66[] values() {
        return (a66[]) $VALUES.clone();
    }

    public final b66 a() {
        switch (z56.a[ordinal()]) {
            case 1:
            case 2:
                return b66.c;
            case 3:
            case 4:
                return b66.d;
            case 5:
                return b66.e;
            case 6:
                return b66.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
