package defpackage;
public final class qw9 {
    public static final qw9 a;
    public static final qw9 b;
    public static final qw9 c;
    public static final qw9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new qw9[]{r0, r1, r3};
    }

    public static qw9 valueOf(String str) {
        return (qw9) Enum.valueOf(qw9.class, str);
    }

    public static qw9[] values() {
        return (qw9[]) d.clone();
    }
}
