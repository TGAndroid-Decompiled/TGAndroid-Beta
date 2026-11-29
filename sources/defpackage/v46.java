package defpackage;
public final class v46 {
    private static final v46[] $VALUES;
    public static final t46 Companion;
    public static final v46 ON_ANY;
    public static final v46 ON_CREATE;
    public static final v46 ON_DESTROY;
    public static final v46 ON_PAUSE;
    public static final v46 ON_RESUME;
    public static final v46 ON_START;
    public static final v46 ON_STOP;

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
        $VALUES = new v46[]{r0, r1, r3, r5, r7, r9, r11};
        Companion = new Object();
    }

    public static v46 valueOf(String str) {
        return (v46) Enum.valueOf(v46.class, str);
    }

    public static v46[] values() {
        return (v46[]) $VALUES.clone();
    }

    public final w46 a() {
        switch (u46.a[ordinal()]) {
            case 1:
            case 2:
                return w46.c;
            case 3:
            case 4:
                return w46.d;
            case 5:
                return w46.e;
            case 6:
                return w46.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
