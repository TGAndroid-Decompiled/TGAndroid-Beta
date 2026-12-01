package defpackage;
public final class b66 {
    public static final b66 a;
    public static final b66 b;
    public static final b66 c;
    public static final b66 d;
    public static final b66 e;
    public static final b66[] f;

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
        f = new b66[]{r0, r1, r3, r5, r7};
    }

    public static b66 valueOf(String str) {
        return (b66) Enum.valueOf(b66.class, str);
    }

    public static b66[] values() {
        return (b66[]) f.clone();
    }
}
