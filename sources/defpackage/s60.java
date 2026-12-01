package defpackage;
public final class s60 implements dv7 {
    public static final s60 a = new Object();
    public static final pc4 b = pc4.c("pc");
    public static final pc4 c = pc4.c("symbol");
    public static final pc4 d = pc4.c("file");
    public static final pc4 e = pc4.c("offset");
    public static final pc4 f = pc4.c("importance");

    @Override
    public final void a(Object obj, Object obj2) {
        r03 r03Var = (r03) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.g(b, ((m90) r03Var).a);
        m90 m90Var = (m90) r03Var;
        ev7Var.a(c, m90Var.b);
        ev7Var.a(d, m90Var.c);
        ev7Var.g(e, m90Var.d);
        ev7Var.e(f, m90Var.e);
    }
}
