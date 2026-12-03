package defpackage;
public final class cob {
    public static final cob a;
    public static final cob b;
    public static final cob c;
    public static final cob[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new cob[]{r0, r1, r3};
    }

    public static cob valueOf(String str) {
        return (cob) Enum.valueOf(cob.class, str);
    }

    public static cob[] values() {
        return (cob[]) d.clone();
    }
}
