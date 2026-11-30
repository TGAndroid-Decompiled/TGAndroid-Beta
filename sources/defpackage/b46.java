package defpackage;
public final class b46 {
    public static final b46 a;
    public static final b46 b;
    public static final b46 c;
    public static final b46 d;
    public static final b46 e;
    public static final b46[] f;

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
        f = new b46[]{r0, r1, r3, r5, r7};
    }

    public static b46 valueOf(String str) {
        return (b46) Enum.valueOf(b46.class, str);
    }

    public static b46[] values() {
        return (b46[]) f.clone();
    }
}
