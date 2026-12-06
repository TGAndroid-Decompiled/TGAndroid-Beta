package defpackage;
public final class l76 {
    public static final l76 a;
    public static final l76 b;
    public static final l76 c;
    public static final l76 d;
    public static final l76 e;
    public static final l76[] f;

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
        f = new l76[]{r0, r1, r3, r5, r7};
    }

    public static l76 valueOf(String str) {
        return (l76) Enum.valueOf(l76.class, str);
    }

    public static l76[] values() {
        return (l76[]) f.clone();
    }
}
