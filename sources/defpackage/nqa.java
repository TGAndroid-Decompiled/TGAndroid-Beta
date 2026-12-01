package defpackage;
public final class nqa {
    public static final nqa a;
    public static final nqa b;
    public static final nqa[] c;

    static {
        ?? r0 = new Enum("GLASS", 0);
        a = r0;
        ?? r1 = new Enum("ACCENT", 1);
        b = r1;
        c = new nqa[]{r0, r1};
    }

    public static nqa valueOf(String str) {
        return (nqa) Enum.valueOf(nqa.class, str);
    }

    public static nqa[] values() {
        return (nqa[]) c.clone();
    }
}
