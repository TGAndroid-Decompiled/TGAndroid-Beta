package defpackage;
public final class p96 {
    public static final p96 a;
    public static final p96 b;
    public static final p96 c;
    public static final p96 d;
    public static final p96 e;
    public static final p96[] f;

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
        f = new p96[]{r0, r1, r3, r5, r7};
    }

    public static p96 valueOf(String str) {
        return (p96) Enum.valueOf(p96.class, str);
    }

    public static p96[] values() {
        return (p96[]) f.clone();
    }
}
