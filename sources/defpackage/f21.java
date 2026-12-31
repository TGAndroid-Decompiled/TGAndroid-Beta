package defpackage;
public final class f21 {
    public static final f21 a;
    public static final f21 b;
    public static final f21 c;
    public static final f21[] d;

    static {
        ?? r0 = new Enum("SUSPEND", 0);
        a = r0;
        ?? r1 = new Enum("DROP_OLDEST", 1);
        b = r1;
        ?? r3 = new Enum("DROP_LATEST", 2);
        c = r3;
        d = new f21[]{r0, r1, r3};
    }

    public static f21 valueOf(String str) {
        return (f21) Enum.valueOf(f21.class, str);
    }

    public static f21[] values() {
        return (f21[]) d.clone();
    }
}
