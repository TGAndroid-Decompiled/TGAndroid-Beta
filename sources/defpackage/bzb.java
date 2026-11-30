package defpackage;
public enum bzb extends izb {
    public bzb() {
        super("AfterDoctypeSystemIdentifier", 64);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            dxb dxbVar = izb.a;
            if (d != '>') {
                if (d != 65535) {
                    swbVar.m(this);
                    swbVar.c = izb.D0;
                    return;
                }
                swbVar.l(this);
                swbVar.j();
                swbVar.c = dxbVar;
                return;
            }
            swbVar.j();
            swbVar.c = dxbVar;
        }
    }
}
