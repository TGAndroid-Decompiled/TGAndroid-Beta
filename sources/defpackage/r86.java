package defpackage;
public final class r86 {
    private static final r86[] $VALUES;
    public static final p86 Companion;
    public static final r86 ON_ANY;
    public static final r86 ON_CREATE;
    public static final r86 ON_DESTROY;
    public static final r86 ON_PAUSE;
    public static final r86 ON_RESUME;
    public static final r86 ON_START;
    public static final r86 ON_STOP;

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
        $VALUES = new r86[]{r0, r1, r3, r5, r7, r9, r11};
        Companion = new Object();
    }

    public static r86 valueOf(String str) {
        return (r86) Enum.valueOf(r86.class, str);
    }

    public static r86[] values() {
        return (r86[]) $VALUES.clone();
    }

    public final s86 a() {
        switch (q86.a[ordinal()]) {
            case 1:
            case 2:
                return s86.c;
            case 3:
            case 4:
                return s86.d;
            case 5:
                return s86.e;
            case 6:
                return s86.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
