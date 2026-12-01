package defpackage;
public final class a60 implements dv7 {
    public static final a60 a = new Object();
    public static final pc4 b = pc4.c("arch");
    public static final pc4 c = pc4.c("libraryName");
    public static final pc4 d = pc4.c("buildId");

    @Override
    public final void a(Object obj, Object obj2) {
        e03 e03Var = (e03) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.a(b, ((q80) e03Var).a);
        q80 q80Var = (q80) e03Var;
        ev7Var.a(c, q80Var.b);
        ev7Var.a(d, q80Var.c);
    }
}
