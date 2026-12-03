package defpackage;
public final class f7c {
    public static final f7c a;
    public static final f7c b;
    public static final f7c c;
    public static final f7c[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new f7c[]{r0, r1, r3};
    }

    public static f7c valueOf(String str) {
        return (f7c) Enum.valueOf(f7c.class, str);
    }

    public static f7c[] values() {
        return (f7c[]) d.clone();
    }
}
