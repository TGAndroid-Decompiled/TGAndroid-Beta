package defpackage;
public final class d70 implements gx7 {
    public static final d70 a = new Object();
    public static final ud4 b = ud4.c("type");
    public static final ud4 c = ud4.c("reason");
    public static final ud4 d = ud4.c("frames");
    public static final ud4 e = ud4.c("causedBy");
    public static final ud4 f = ud4.c("overflowCount");

    @Override
    public final void a(Object obj, Object obj2) {
        i13 i13Var = (i13) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.a(b, ((w90) i13Var).a);
        w90 w90Var = (w90) i13Var;
        hx7Var.a(c, w90Var.b);
        hx7Var.a(d, w90Var.c);
        hx7Var.a(e, w90Var.d);
        hx7Var.e(f, w90Var.e);
    }
}
