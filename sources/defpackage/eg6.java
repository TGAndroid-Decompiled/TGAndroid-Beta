package defpackage;
public final class eg6 {
    public static final eg6 a;
    public static final eg6 b;
    public static final eg6 c;
    public static final eg6 d;
    public static final eg6 e;
    public static final eg6[] f;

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
        f = new eg6[]{r0, r1, r3, r5, r7};
    }

    public static eg6 valueOf(String str) {
        return (eg6) Enum.valueOf(eg6.class, str);
    }

    public static eg6[] values() {
        return (eg6[]) f.clone();
    }
}
