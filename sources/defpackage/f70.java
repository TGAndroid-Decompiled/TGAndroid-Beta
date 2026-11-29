package defpackage;
public final class f70 implements et7 {
    public static final f70 a = new Object();
    public static final vb4 b = vb4.c("type");
    public static final vb4 c = vb4.c("reason");
    public static final vb4 d = vb4.c("frames");
    public static final vb4 e = vb4.c("causedBy");
    public static final vb4 f = vb4.c("overflowCount");

    @Override
    public final void a(Object obj, Object obj2) {
        r03 r03Var = (r03) obj;
        ft7 ft7Var = (ft7) obj2;
        ft7Var.a(b, ((y90) r03Var).a);
        y90 y90Var = (y90) r03Var;
        ft7Var.a(c, y90Var.b);
        ft7Var.a(d, y90Var.c);
        ft7Var.a(e, y90Var.d);
        ft7Var.e(f, y90Var.e);
    }
}
