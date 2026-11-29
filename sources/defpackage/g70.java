package defpackage;
public final class g70 implements et7 {
    public static final g70 a = new Object();
    public static final vb4 b = vb4.c("name");
    public static final vb4 c = vb4.c("code");
    public static final vb4 d = vb4.c("address");

    @Override
    public final void a(Object obj, Object obj2) {
        s03 s03Var = (s03) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.a(b, ((z90) s03Var).a);
        z90 z90Var = (z90) s03Var;
        ft7Var.a(c, z90Var.b);
        ft7Var.g(d, z90Var.c);
    }
}
