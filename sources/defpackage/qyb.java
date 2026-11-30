package defpackage;
public enum qyb extends p0c {
    public qyb() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(zxb zxbVar, kk1 kk1Var) {
        if (kk1Var.o()) {
            zxbVar.e();
            zxbVar.h.append(kk1Var.i());
            zxbVar.h("<" + kk1Var.i());
            zxbVar.a(p0c.R);
        } else if (kk1Var.m('/')) {
            zxbVar.e();
            zxbVar.a(p0c.P);
        } else {
            zxbVar.f('<');
            zxbVar.c = p0c.L;
        }
    }
}
