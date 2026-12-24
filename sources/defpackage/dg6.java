package defpackage;
public final class dg6 {
    private static final dg6[] $VALUES;
    public static final bg6 Companion;
    public static final dg6 ON_ANY;
    public static final dg6 ON_CREATE;
    public static final dg6 ON_DESTROY;
    public static final dg6 ON_PAUSE;
    public static final dg6 ON_RESUME;
    public static final dg6 ON_START;
    public static final dg6 ON_STOP;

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
        $VALUES = new dg6[]{r0, r1, r3, r5, r7, r9, r11};
        Companion = new Object();
    }

    public static dg6 valueOf(String str) {
        return (dg6) Enum.valueOf(dg6.class, str);
    }

    public static dg6[] values() {
        return (dg6[]) $VALUES.clone();
    }

    public final eg6 a() {
        switch (cg6.a[ordinal()]) {
            case 1:
            case 2:
                return eg6.c;
            case 3:
            case 4:
                return eg6.d;
            case 5:
                return eg6.e;
            case 6:
                return eg6.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
