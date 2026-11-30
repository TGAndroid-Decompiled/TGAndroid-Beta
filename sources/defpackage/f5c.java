package defpackage;
public final class f5c {
    public static final f5c a;
    public static final f5c b;
    public static final f5c c;
    public static final f5c[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new f5c[]{r0, r1, r3};
    }

    public static f5c valueOf(String str) {
        return (f5c) Enum.valueOf(f5c.class, str);
    }

    public static f5c[] values() {
        return (f5c[]) d.clone();
    }
}
