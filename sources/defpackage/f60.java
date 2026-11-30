package defpackage;
public final class f60 implements us7 {
    public static final f60 a = new Object();
    public static final ob4 b = ob4.c("type");
    public static final ob4 c = ob4.c("reason");
    public static final ob4 d = ob4.c("frames");
    public static final ob4 e = ob4.c("causedBy");
    public static final ob4 f = ob4.c("overflowCount");

    @Override
    public final void a(Object obj, Object obj2) {
        vz2 vz2Var = (vz2) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.a(b, ((y80) vz2Var).a);
        y80 y80Var = (y80) vz2Var;
        vs7Var.a(c, y80Var.b);
        vs7Var.a(d, y80Var.c);
        vs7Var.a(e, y80Var.d);
        vs7Var.e(f, y80Var.e);
    }
}
