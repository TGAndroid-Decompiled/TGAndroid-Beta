package defpackage;
public final class c90 implements sy7 {
    public static final c90 a = new Object();
    public static final ce4 b = ce4.c("eventType");
    public static final ce4 c = ce4.c("sessionData");
    public static final ce4 d = ce4.c("applicationInfo");

    @Override
    public final void a(Object obj, Object obj2) {
        uha uhaVar = (uha) obj;
        ty7 ty7Var = (ty7) obj2;
        uhaVar.getClass();
        ty7Var.a(b, s74.SESSION_START);
        ty7Var.a(c, uhaVar.a);
        ty7Var.a(d, uhaVar.b);
    }
}
