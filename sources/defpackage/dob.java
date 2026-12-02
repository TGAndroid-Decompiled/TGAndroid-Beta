package defpackage;
public final class dob {
    public static final dob a;
    public static final dob b;
    public static final dob c;
    public static final dob[] d;

    static {
        ?? r0 = new Enum("LEFT", 0);
        a = r0;
        ?? r1 = new Enum("CENTER", 1);
        b = r1;
        ?? r3 = new Enum("RIGHT", 2);
        c = r3;
        d = new dob[]{r0, r1, r3};
    }

    public static dob valueOf(String str) {
        return (dob) Enum.valueOf(dob.class, str);
    }

    public static dob[] values() {
        return (dob[]) d.clone();
    }
}
