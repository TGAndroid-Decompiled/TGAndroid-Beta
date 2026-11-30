package defpackage;
public final class e56 {
    public static final e56 a;
    public static final e56 b;
    public static final e56 c;
    public static final e56 d;
    public static final e56 e;
    public static final e56[] f;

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
        f = new e56[]{r0, r1, r3, r5, r7};
    }

    public static e56 valueOf(String str) {
        return (e56) Enum.valueOf(e56.class, str);
    }

    public static e56[] values() {
        return (e56[]) f.clone();
    }
}
