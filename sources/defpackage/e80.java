package defpackage;
public final class e80 implements dv7 {
    public static final e80 a = new Object();
    public static final pc4 b = pc4.c("eventType");
    public static final pc4 c = pc4.c("sessionData");
    public static final pc4 d = pc4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        oea oeaVar = (oea) obj;
        ev7 ev7Var = (ev7) obj2;
        oeaVar.getClass();
        ev7Var.a(b, p64.SESSION_START);
        ev7Var.a(c, oeaVar.a);
        ev7Var.a(d, oeaVar.b);
    }
}
