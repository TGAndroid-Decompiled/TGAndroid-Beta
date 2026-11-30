package defpackage;
public final class ql5 {
    public static final ql5 a;
    public static final ql5 b;
    public static final ql5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new ql5[]{r0, r1};
    }

    public static ql5 valueOf(String str) {
        return (ql5) Enum.valueOf(ql5.class, str);
    }

    public static ql5[] values() {
        return (ql5[]) c.clone();
    }
}
