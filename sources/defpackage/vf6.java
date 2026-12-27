package defpackage;
public final class vf6 {
    private static final vf6[] $VALUES;
    public static final tf6 Companion;
    public static final vf6 ON_ANY;
    public static final vf6 ON_CREATE;
    public static final vf6 ON_DESTROY;
    public static final vf6 ON_PAUSE;
    public static final vf6 ON_RESUME;
    public static final vf6 ON_START;
    public static final vf6 ON_STOP;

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
        $VALUES = new vf6[]{r0, r1, r3, r5, r7, r9, r11};
        Companion = new Object();
    }

    public static vf6 valueOf(String str) {
        return (vf6) Enum.valueOf(vf6.class, str);
    }

    public static vf6[] values() {
        return (vf6[]) $VALUES.clone();
    }

    public final wf6 a() {
        switch (uf6.a[ordinal()]) {
            case 1:
            case 2:
                return wf6.c;
            case 3:
            case 4:
                return wf6.d;
            case 5:
                return wf6.e;
            case 6:
                return wf6.a;
            default:
                throw new IllegalArgumentException(this + " has no target state");
        }
    }
}
