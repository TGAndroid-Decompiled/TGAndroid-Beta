package defpackage;
public final class u96 {
    public static final u96 a;
    public static final u96 b;
    public static final u96 c;
    public static final u96 d;
    public static final u96 e;
    public static final u96[] f;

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
        f = new u96[]{r0, r1, r3, r5, r7};
    }

    public static u96 valueOf(String str) {
        return (u96) Enum.valueOf(u96.class, str);
    }

    public static u96[] values() {
        return (u96[]) f.clone();
    }
}
