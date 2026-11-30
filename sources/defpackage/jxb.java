package defpackage;
public enum jxb extends izb {
    public jxb() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        if (kk1Var.o()) {
            swbVar.e();
            swbVar.h.append(kk1Var.i());
            swbVar.h("<" + kk1Var.i());
            swbVar.a(izb.R);
        } else if (kk1Var.m('/')) {
            swbVar.e();
            swbVar.a(izb.P);
        } else {
            swbVar.f('<');
            swbVar.c = izb.L;
        }
    }
}
