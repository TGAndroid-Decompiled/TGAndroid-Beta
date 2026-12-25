package defpackage;
public final class bg6 {
    public static final bg6 a;
    public static final bg6 b;
    public static final bg6 c;
    public static final bg6 d;
    public static final bg6 e;
    public static final bg6[] f;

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
        f = new bg6[]{r0, r1, r3, r5, r7};
    }

    public static bg6 valueOf(String str) {
        return (bg6) Enum.valueOf(bg6.class, str);
    }

    public static bg6[] values() {
        return (bg6[]) f.clone();
    }
}
