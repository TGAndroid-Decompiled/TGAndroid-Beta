package defpackage;
public final class h80 implements s08 {
    public static final h80 a = new Object();
    public static final lf4 b = lf4.c("type");
    public static final lf4 c = lf4.c("reason");
    public static final lf4 d = lf4.c("frames");
    public static final lf4 e = lf4.c("causedBy");
    public static final lf4 f = lf4.c("overflowCount");

    @Override
    public final void a(Object obj, Object obj2) {
        i13 i13Var = (i13) obj;
        t08 t08Var = (t08) obj2;
        t08Var.a(b, ((ab0) i13Var).a);
        ab0 ab0Var = (ab0) i13Var;
        t08Var.a(c, ab0Var.b);
        t08Var.a(d, ab0Var.c);
        t08Var.a(e, ab0Var.d);
        t08Var.e(f, ab0Var.e);
    }
}
