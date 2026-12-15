package defpackage;
public final class o96 {
    public static final o96 a;
    public static final o96 b;
    public static final o96 c;
    public static final o96 d;
    public static final o96 e;
    public static final o96[] f;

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
        f = new o96[]{r0, r1, r3, r5, r7};
    }

    public static o96 valueOf(String str) {
        return (o96) Enum.valueOf(o96.class, str);
    }

    public static o96[] values() {
        return (o96[]) f.clone();
    }
}
