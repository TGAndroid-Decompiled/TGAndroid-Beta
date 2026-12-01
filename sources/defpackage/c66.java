package defpackage;
public final class c66 {
    public static final c66 a;
    public static final c66 b;
    public static final c66 c;
    public static final c66 d;
    public static final c66 e;
    public static final c66[] f;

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
        f = new c66[]{r0, r1, r3, r5, r7};
    }

    public static c66 valueOf(String str) {
        return (c66) Enum.valueOf(c66.class, str);
    }

    public static c66[] values() {
        return (c66[]) f.clone();
    }
}
