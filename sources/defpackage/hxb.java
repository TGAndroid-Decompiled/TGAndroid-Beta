package defpackage;
public enum hxb extends izb {
    public hxb() {
        super("ScriptDataEscapedDash", 22);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        if (kk1Var.j()) {
            swbVar.l(this);
            swbVar.c = izb.a;
            return;
        }
        char d = kk1Var.d();
        gxb gxbVar = izb.L;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    swbVar.f(d);
                    swbVar.c = gxbVar;
                    return;
                }
                swbVar.c = izb.O;
                return;
            }
            swbVar.f(d);
            swbVar.c = izb.N;
            return;
        }
        swbVar.m(this);
        swbVar.f((char) 65533);
        swbVar.c = gxbVar;
    }
}
