package defpackage;
public final class vr9 {
    public static final vr9 a;
    public static final vr9 b;
    public static final vr9 c;
    public static final vr9[] d;

    static {
        ?? r0 = new Enum("HIGH", 0);
        a = r0;
        ?? r1 = new Enum("MEDIUM", 1);
        b = r1;
        ?? r3 = new Enum("LOW", 2);
        c = r3;
        d = new vr9[]{r0, r1, r3};
    }

    public static vr9 valueOf(String str) {
        return (vr9) Enum.valueOf(vr9.class, str);
    }

    public static vr9[] values() {
        return (vr9[]) d.clone();
    }
}
