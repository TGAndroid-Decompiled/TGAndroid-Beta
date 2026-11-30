package defpackage;
public final class d56 {
    private static final d56[] $VALUES;
    public static final b56 Companion;
    public static final d56 ON_ANY;
    public static final d56 ON_CREATE;
    public static final d56 ON_DESTROY;
    public static final d56 ON_PAUSE;
    public static final d56 ON_RESUME;
    public static final d56 ON_START;
    public static final d56 ON_STOP;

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
        $VALUES = new d56[]{r0, r1, r3, r5, r7, r9, r11};
        Companion = new Object();
    }

    public static d56 valueOf(String str) {
        return (d56) Enum.valueOf(d56.class, str);
    }

    public static d56[] values() {
        return (d56[]) $VALUES.clone();
    }

    public final e56 a() {
        switch (c56.a[ordinal()]) {
            case 1:
            case 2:
                return e56.c;
            case 3:
            case 4:
                return e56.d;
            case 5:
                return e56.e;
            case 6:
                return e56.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
