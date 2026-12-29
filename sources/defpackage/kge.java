package defpackage;
public final class kge {
    public static final kge a;
    public static final kge b;
    public static final kge c;
    public static final kge[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new kge[]{r0, r1, r3};
    }

    public static kge valueOf(String str) {
        return (kge) Enum.valueOf(kge.class, str);
    }

    public static kge[] values() {
        return (kge[]) d.clone();
    }
}
