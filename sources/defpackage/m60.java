package defpackage;
public final class m60 implements dv7 {
    public static final m60 a = new Object();
    public static final pc4 b = pc4.c("execution");
    public static final pc4 c = pc4.c("customAttributes");
    public static final pc4 d = pc4.c("internalKeys");
    public static final pc4 e = pc4.c("background");
    public static final pc4 f = pc4.c("currentProcessDetails");
    public static final pc4 g = pc4.c("appProcessDetails");
    public static final pc4 h = pc4.c("uiOrientation");

    @Override
    public final void a(Object obj, Object obj2) {
        v03 v03Var = (v03) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.a(b, ((f90) v03Var).a);
        f90 f90Var = (f90) v03Var;
        ev7Var.a(c, f90Var.b);
        ev7Var.a(d, f90Var.c);
        ev7Var.a(e, f90Var.d);
        ev7Var.a(f, f90Var.e);
        ev7Var.a(g, f90Var.f);
        ev7Var.e(h, f90Var.g);
    }
}
