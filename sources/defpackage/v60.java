package defpackage;
public final class v60 implements dv7 {
    public static final v60 a = new Object();
    public static final pc4 b = pc4.c("timestamp");
    public static final pc4 c = pc4.c("type");
    public static final pc4 d = pc4.c("app");
    public static final pc4 e = pc4.c("device");
    public static final pc4 f = pc4.c("log");
    public static final pc4 g = pc4.c("rollouts");

    @Override
    public final void a(Object obj, Object obj2) {
        b13 b13Var = (b13) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.g(b, ((d90) b13Var).a);
        d90 d90Var = (d90) b13Var;
        ev7Var.a(c, d90Var.b);
        ev7Var.a(d, d90Var.c);
        ev7Var.a(e, d90Var.d);
        ev7Var.a(f, d90Var.e);
        ev7Var.a(g, d90Var.f);
    }
}
