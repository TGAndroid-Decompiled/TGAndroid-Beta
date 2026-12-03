package defpackage;
public final class no5 {
    public static final no5 a;
    public static final no5 b;
    public static final no5[] c;

    static {
        ?? r0 = new Enum("BACK", 0);
        a = r0;
        ?? r1 = new Enum("MENU", 1);
        b = r1;
        c = new no5[]{r0, r1};
    }

    public static no5 valueOf(String str) {
        return (no5) Enum.valueOf(no5.class, str);
    }

    public static no5[] values() {
        return (no5[]) c.clone();
    }
}
