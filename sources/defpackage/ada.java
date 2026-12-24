package defpackage;
public final class ada {
    public static final ada a;
    public static final ada b;
    public static final ada[] c;

    static {
        ?? r0 = new Enum("LINE", 0);
        a = r0;
        ?? r1 = new Enum("TAB", 1);
        b = r1;
        c = new ada[]{r0, r1};
    }

    public static ada valueOf(String str) {
        return (ada) Enum.valueOf(ada.class, str);
    }

    public static ada[] values() {
        return (ada[]) c.clone();
    }
}
