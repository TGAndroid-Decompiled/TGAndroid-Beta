package defpackage;
public final class v66 {
    public static final v66 a;
    public static final v66 b;
    public static final v66 c;
    public static final v66 d;
    public static final v66 e;
    public static final v66[] f;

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
        f = new v66[]{r0, r1, r3, r5, r7};
    }

    public static v66 valueOf(String str) {
        return (v66) Enum.valueOf(v66.class, str);
    }

    public static v66[] values() {
        return (v66[]) f.clone();
    }
}
