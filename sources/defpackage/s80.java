package defpackage;
public final class s80 implements s08 {
    public static final s80 a = new Object();
    public static final lf4 b = lf4.c("platform");
    public static final lf4 c = lf4.c("version");
    public static final lf4 d = lf4.c("buildVersion");
    public static final lf4 e = lf4.c("jailbroken");

    @Override
    public final void a(Object obj, Object obj2) {
        v13 v13Var = (v13) obj;
        t08 t08Var = (t08) obj2;
        t08Var.e(b, ((ob0) v13Var).a);
        ob0 ob0Var = (ob0) v13Var;
        t08Var.a(c, ob0Var.b);
        t08Var.a(d, ob0Var.c);
        t08Var.d(e, ob0Var.d);
    }
}
