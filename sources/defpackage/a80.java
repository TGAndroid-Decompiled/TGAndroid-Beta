package defpackage;
public final class a80 implements j58 {
    public static final a80 a = new Object();
    public static final fi4 b = fi4.c("name");
    public static final fi4 c = fi4.c("code");
    public static final fi4 d = fi4.c("address");

    @Override
    public final void a(Object obj, Object obj2) {
        i33 i33Var = (i33) obj;
        k58 k58Var = (k58) obj2;
        k58Var.a(b, ((ta0) i33Var).a);
        ta0 ta0Var = (ta0) i33Var;
        k58Var.a(c, ta0Var.b);
        k58Var.g(d, ta0Var.c);
    }
}
