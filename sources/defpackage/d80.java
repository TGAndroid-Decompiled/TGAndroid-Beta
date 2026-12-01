package defpackage;
public final class d80 implements dv7 {
    public static final d80 a = new Object();
    public static final pc4 b = pc4.c("processName");
    public static final pc4 c = pc4.c("pid");
    public static final pc4 d = pc4.c("importance");
    public static final pc4 e = pc4.c("defaultProcess");

    @Override
    public final void a(Object obj, Object obj2) {
        bt8 bt8Var = (bt8) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.a(b, bt8Var.a);
        ev7Var.e(c, bt8Var.b);
        ev7Var.e(d, bt8Var.c);
        ev7Var.d(e, bt8Var.d);
    }
}
