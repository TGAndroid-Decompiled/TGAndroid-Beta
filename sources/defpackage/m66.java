package defpackage;
public final class m66 {
    private static final m66[] $VALUES;
    public static final k66 Companion;
    public static final m66 ON_ANY;
    public static final m66 ON_CREATE;
    public static final m66 ON_DESTROY;
    public static final m66 ON_PAUSE;
    public static final m66 ON_RESUME;
    public static final m66 ON_START;
    public static final m66 ON_STOP;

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
        $VALUES = new m66[]{r0, r1, r3, r5, r7, r9, r11};
        Companion = new Object();
    }

    public static m66 valueOf(String str) {
        return (m66) Enum.valueOf(m66.class, str);
    }

    public static m66[] values() {
        return (m66[]) $VALUES.clone();
    }

    public final n66 a() {
        switch (l66.a[ordinal()]) {
            case 1:
            case 2:
                return n66.c;
            case 3:
            case 4:
                return n66.d;
            case 5:
                return n66.e;
            case 6:
                return n66.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
