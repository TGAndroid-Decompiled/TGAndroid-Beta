package defpackage;
public final class p60 implements dv7 {
    public static final p60 a = new Object();
    public static final pc4 b = pc4.c("type");
    public static final pc4 c = pc4.c("reason");
    public static final pc4 d = pc4.c("frames");
    public static final pc4 e = pc4.c("causedBy");
    public static final pc4 f = pc4.c("overflowCount");

    @Override
    public final void a(Object obj, Object obj2) {
        p03 p03Var = (p03) obj;
        ev7 ev7Var = (ev7) obj2;
        ev7Var.a(b, ((i90) p03Var).a);
        i90 i90Var = (i90) p03Var;
        ev7Var.a(c, i90Var.b);
        ev7Var.a(d, i90Var.c);
        ev7Var.a(e, i90Var.d);
        ev7Var.e(f, i90Var.e);
    }
}
