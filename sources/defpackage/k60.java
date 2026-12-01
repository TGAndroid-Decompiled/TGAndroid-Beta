package defpackage;
public final class k60 implements dv7 {
    public static final k60 a = new Object();
    public static final pc4 b = pc4.c("arch");
    public static final pc4 c = pc4.c("model");
    public static final pc4 d = pc4.c("cores");
    public static final pc4 e = pc4.c("ram");
    public static final pc4 f = pc4.c("diskSpace");
    public static final pc4 g = pc4.c("simulator");
    public static final pc4 h = pc4.c("state");
    public static final pc4 i = pc4.c("manufacturer");
    public static final pc4 j = pc4.c("modelClass");

    @Override
    public final void a(Object obj, Object obj2) {
        n03 n03Var = (n03) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.e(b, ((b90) n03Var).a);
        b90 b90Var = (b90) n03Var;
        ev7Var.a(c, b90Var.b);
        ev7Var.e(d, b90Var.c);
        ev7Var.g(e, b90Var.d);
        ev7Var.g(f, b90Var.e);
        ev7Var.d(g, b90Var.f);
        ev7Var.e(h, b90Var.g);
        ev7Var.a(i, b90Var.h);
        ev7Var.a(j, b90Var.i);
    }
}
