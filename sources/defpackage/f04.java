package defpackage;
public final class f04 {
    public static final f04 a;
    public static final f04 b;
    public static final f04 c;
    public static final f04[] d;

    static {
        ?? r0 = new Enum("NONE", 0);
        a = r0;
        ?? r1 = new Enum("VERTICAL", 1);
        b = r1;
        ?? r3 = new Enum("FULL", 2);
        c = r3;
        d = new f04[]{r0, r1, r3};
    }

    public static f04 valueOf(String str) {
        return (f04) Enum.valueOf(f04.class, str);
    }

    public static f04[] values() {
        return (f04[]) d.clone();
    }
}
