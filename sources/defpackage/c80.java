package defpackage;
public final class c80 implements j58 {
    public static final c80 a = new Object();
    public static final fi4 b = fi4.c("pc");
    public static final fi4 c = fi4.c("symbol");
    public static final fi4 d = fi4.c("file");
    public static final fi4 e = fi4.c("offset");
    public static final fi4 f = fi4.c("importance");

    @Override
    public final void a(Object obj, Object obj2) {
        j33 j33Var = (j33) obj;
        k58 k58Var = (k58) obj2;
        k58Var.g(b, ((wa0) j33Var).a);
        wa0 wa0Var = (wa0) j33Var;
        k58Var.a(c, wa0Var.b);
        k58Var.a(d, wa0Var.c);
        k58Var.g(e, wa0Var.d);
        k58Var.e(f, wa0Var.e);
    }
}
