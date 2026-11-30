package defpackage;
public enum byb extends izb {
    public byb() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        txb txbVar = izb.X;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                dxb dxbVar = izb.a;
                if (d != '>') {
                    if (d != 65535) {
                        swbVar.m(this);
                        kk1Var.q();
                        swbVar.c = txbVar;
                        return;
                    }
                    swbVar.l(this);
                    swbVar.c = dxbVar;
                    return;
                }
                swbVar.k();
                swbVar.c = dxbVar;
                return;
            }
            swbVar.c = izb.f0;
            return;
        }
        swbVar.c = txbVar;
    }
}
