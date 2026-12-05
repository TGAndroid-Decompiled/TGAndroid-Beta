package defpackage;
public final class h70 implements gx7 {
    public static final h70 a = new Object();
    public static final ud4 b = ud4.c("processName");
    public static final ud4 c = ud4.c("pid");
    public static final ud4 d = ud4.c("importance");
    public static final ud4 e = ud4.c("defaultProcess");

    @Override
    public final void a(Object obj, Object obj2) {
        n13 n13Var = (n13) obj;
        hx7 hx7Var = (hx7) obj2;
        hx7Var.a(b, ((ba0) n13Var).a);
        ba0 ba0Var = (ba0) n13Var;
        hx7Var.e(c, ba0Var.b);
        hx7Var.e(d, ba0Var.c);
        hx7Var.d(e, ba0Var.d);
    }
}
