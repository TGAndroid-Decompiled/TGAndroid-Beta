package defpackage;
public final class t60 implements dv7 {
    public static final t60 a = new Object();
    public static final pc4 b = pc4.c("processName");
    public static final pc4 c = pc4.c("pid");
    public static final pc4 d = pc4.c("importance");
    public static final pc4 e = pc4.c("defaultProcess");

    @Override
    public final void a(Object obj, Object obj2) {
        u03 u03Var = (u03) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.a(b, ((n90) u03Var).a);
        n90 n90Var = (n90) u03Var;
        ev7Var.e(c, n90Var.b);
        ev7Var.e(d, n90Var.c);
        ev7Var.d(e, n90Var.d);
    }
}
