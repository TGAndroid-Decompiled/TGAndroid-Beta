package defpackage;
public final class b21 {
    public static final b21 a;
    public static final b21 b;
    public static final b21 c;
    public static final b21[] d;

    static {
        ?? r0 = new Enum("SUSPEND", 0);
        a = r0;
        ?? r1 = new Enum("DROP_OLDEST", 1);
        b = r1;
        ?? r3 = new Enum("DROP_LATEST", 2);
        c = r3;
        d = new b21[]{r0, r1, r3};
    }

    public static b21 valueOf(String str) {
        return (b21) Enum.valueOf(b21.class, str);
    }

    public static b21[] values() {
        return (b21[]) d.clone();
    }
}
