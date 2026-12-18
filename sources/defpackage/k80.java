package defpackage;
public final class k80 implements j58 {
    public static final k80 a = new Object();
    public static final fi4 b = fi4.c("platform");
    public static final fi4 c = fi4.c("version");
    public static final fi4 d = fi4.c("buildVersion");
    public static final fi4 e = fi4.c("jailbroken");

    @Override
    public final void a(Object obj, Object obj2) {
        u33 u33Var = (u33) obj;
        k58 k58Var = (k58) obj2;
        k58Var.e(b, ((gb0) u33Var).a);
        gb0 gb0Var = (gb0) u33Var;
        k58Var.a(c, gb0Var.b);
        k58Var.a(d, gb0Var.c);
        k58Var.d(e, gb0Var.d);
    }
}
