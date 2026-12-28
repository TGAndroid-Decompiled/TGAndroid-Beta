package defpackage;
public final class jwe {
    public static final jwe a;
    public static final jwe b;
    public static final jwe c;
    public static final jwe[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new jwe[]{r0, r1, r3};
    }

    public static jwe valueOf(String str) {
        return (jwe) Enum.valueOf(jwe.class, str);
    }

    public static jwe[] values() {
        return (jwe[]) d.clone();
    }
}
