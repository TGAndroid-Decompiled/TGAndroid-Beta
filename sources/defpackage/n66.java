package defpackage;
public final class n66 {
    public static final n66 a;
    public static final n66 b;
    public static final n66 c;
    public static final n66 d;
    public static final n66 e;
    public static final n66[] f;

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
        f = new n66[]{r0, r1, r3, r5, r7};
    }

    public static n66 valueOf(String str) {
        return (n66) Enum.valueOf(n66.class, str);
    }

    public static n66[] values() {
        return (n66[]) f.clone();
    }
}
