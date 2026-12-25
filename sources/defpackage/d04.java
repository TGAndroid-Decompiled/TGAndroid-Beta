package defpackage;
public final class d04 {
    public static final d04 a;
    public static final d04 b;
    public static final d04 c;
    public static final d04[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new d04[]{r0, r1, r3};
    }

    public static d04 valueOf(String str) {
        return (d04) Enum.valueOf(d04.class, str);
    }

    public static d04[] values() {
        return (d04[]) d.clone();
    }
}
