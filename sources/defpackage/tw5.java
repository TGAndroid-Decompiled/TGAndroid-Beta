package defpackage;
public final class tw5 {
    public static final tw5 a;
    public static final tw5 b;
    public static final tw5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new tw5[]{r0, r1};
    }

    public static tw5 valueOf(String str) {
        return (tw5) Enum.valueOf(tw5.class, str);
    }

    public static tw5[] values() {
        return (tw5[]) c.clone();
    }
}
