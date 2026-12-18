package defpackage;
public final class ve6 {
    public static final ve6 a;
    public static final ve6 b;
    public static final ve6 c;
    public static final ve6 d;
    public static final ve6 e;
    public static final ve6[] f;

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
        f = new ve6[]{r0, r1, r3, r5, r7};
    }

    public static ve6 valueOf(String str) {
        return (ve6) Enum.valueOf(ve6.class, str);
    }

    public static ve6[] values() {
        return (ve6[]) f.clone();
    }
}
