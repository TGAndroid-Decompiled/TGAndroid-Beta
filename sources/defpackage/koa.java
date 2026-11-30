package defpackage;
public final class koa {
    public static final koa a;
    public static final koa b;
    public static final koa[] c;

    static {
        ?? r0 = new Enum("DEFAULT", 0);
        a = r0;
        ?? r1 = new Enum("RECORDING", 1);
        b = r1;
        c = new koa[]{r0, r1};
    }

    public static koa valueOf(String str) {
        return (koa) Enum.valueOf(koa.class, str);
    }

    public static koa[] values() {
        return (koa[]) c.clone();
    }
}
