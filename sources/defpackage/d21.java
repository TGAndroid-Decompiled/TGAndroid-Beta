package defpackage;
public final class d21 {
    public static final d21 a;
    public static final d21 b;
    public static final d21 c;
    public static final d21[] d;

    static {
        ?? r0 = new Enum("SUSPEND", 0);
        a = r0;
        ?? r1 = new Enum("DROP_OLDEST", 1);
        b = r1;
        ?? r3 = new Enum("DROP_LATEST", 2);
        c = r3;
        d = new d21[]{r0, r1, r3};
    }

    public static d21 valueOf(String str) {
        return (d21) Enum.valueOf(d21.class, str);
    }

    public static d21[] values() {
        return (d21[]) d.clone();
    }
}
