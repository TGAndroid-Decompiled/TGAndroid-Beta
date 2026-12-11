package defpackage;
public final class p86 {
    private static final p86[] $VALUES;
    public static final n86 Companion;
    public static final p86 ON_ANY;
    public static final p86 ON_CREATE;
    public static final p86 ON_DESTROY;
    public static final p86 ON_PAUSE;
    public static final p86 ON_RESUME;
    public static final p86 ON_START;
    public static final p86 ON_STOP;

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
        $VALUES = new p86[]{r0, r1, r3, r5, r7, r9, r11};
        Companion = new Object();
    }

    public static p86 valueOf(String str) {
        return (p86) Enum.valueOf(p86.class, str);
    }

    public static p86[] values() {
        return (p86[]) $VALUES.clone();
    }

    public final q86 a() {
        switch (o86.a[ordinal()]) {
            case 1:
            case 2:
                return q86.c;
            case 3:
            case 4:
                return q86.d;
            case 5:
                return q86.e;
            case 6:
                return q86.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
