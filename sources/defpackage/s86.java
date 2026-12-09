package defpackage;
public final class s86 {
    public static final s86 a;
    public static final s86 b;
    public static final s86 c;
    public static final s86 d;
    public static final s86 e;
    public static final s86[] f;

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
        f = new s86[]{r0, r1, r3, r5, r7};
    }

    public static s86 valueOf(String str) {
        return (s86) Enum.valueOf(s86.class, str);
    }

    public static s86[] values() {
        return (s86[]) f.clone();
    }
}
