package defpackage;
public final class r80 implements gx7 {
    public static final r80 a = new Object();
    public static final ud4 b = ud4.c("processName");
    public static final ud4 c = ud4.c("pid");
    public static final ud4 d = ud4.c("importance");
    public static final ud4 e = ud4.c("defaultProcess");

    @Override
    public final void a(Object obj, Object obj2) {
        dv8 dv8Var = (dv8) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.a(b, dv8Var.a);
        hx7Var.e(c, dv8Var.b);
        hx7Var.e(d, dv8Var.c);
        hx7Var.d(e, dv8Var.d);
    }
}
