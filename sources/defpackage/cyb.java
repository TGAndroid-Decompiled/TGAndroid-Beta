package defpackage;
public enum cyb extends izb {
    public cyb() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        dxb dxbVar = izb.a;
        if (d != '>') {
            if (d != 65535) {
                swbVar.m(this);
                kk1Var.q();
                swbVar.c = izb.X;
                return;
            }
            swbVar.l(this);
            swbVar.c = dxbVar;
            return;
        }
        swbVar.i.l = true;
        swbVar.k();
        swbVar.c = dxbVar;
    }
}
