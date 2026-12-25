package defpackage;
public final class ukc {
    public static final ukc a;
    public static final ukc b;
    public static final ukc c;
    public static final ukc[] d;

    static {
        ?? r0 = new Enum("TOP", 0);
        a = r0;
        ?? r1 = new Enum("LEFT", 1);
        b = r1;
        ?? r3 = new Enum("BOTTOM", 2);
        c = r3;
        d = new ukc[]{r0, r1, r3};
    }

    public static ukc valueOf(String str) {
        return (ukc) Enum.valueOf(ukc.class, str);
    }

    public static ukc[] values() {
        return (ukc[]) d.clone();
    }
}
