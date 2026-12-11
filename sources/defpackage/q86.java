package defpackage;
public final class q86 {
    public static final q86 a;
    public static final q86 b;
    public static final q86 c;
    public static final q86 d;
    public static final q86 e;
    public static final q86[] f;

    static {
        ?? r0 = new Enum("DESTROYED", 0);
        a = r0;
        ?? r1 = new Enum("INITIALIZED", 1);
        b = r1;
        ?? r3 = new Enum("CREATED", 2);
        c = r3;
        ?? r5 = new Enum("STARTED", 3);
        d = r5;
        ?? r7 = new Enum("RESUMED", 4);
        e = r7;
        f = new q86[]{r0, r1, r3, r5, r7};
    }

    public static q86 valueOf(String str) {
        return (q86) Enum.valueOf(q86.class, str);
    }

    public static q86[] values() {
        return (q86[]) f.clone();
    }
}
