package defpackage;
public final class g76 {
    public static final g76 a;
    public static final g76 b;
    public static final g76 c;
    public static final g76 d;
    public static final g76 e;
    public static final g76[] f;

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
        f = new g76[]{r0, r1, r3, r5, r7};
    }

    public static g76 valueOf(String str) {
        return (g76) Enum.valueOf(g76.class, str);
    }

    public static g76[] values() {
        return (g76[]) f.clone();
    }
}
