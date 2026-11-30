package defpackage;
public final class g60 implements us7 {
    public static final g60 a = new Object();
    public static final ob4 b = ob4.c("name");
    public static final ob4 c = ob4.c("code");
    public static final ob4 d = ob4.c("address");

    @Override
    public final void a(Object obj, Object obj2) {
        wz2 wz2Var = (wz2) obj;
        vs7 vs7Var = (vs7) obj2;
        vs7Var.a(b, ((z80) wz2Var).a);
        z80 z80Var = (z80) wz2Var;
        vs7Var.a(c, z80Var.b);
        vs7Var.g(d, z80Var.c);
    }
}
