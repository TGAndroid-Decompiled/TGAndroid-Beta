package defpackage;
public enum qyb extends izb {
    public qyb() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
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
                    swbVar.m(this);
                    swbVar.j();
                    swbVar.c = dxbVar;
                    return;
                }
                swbVar.m(this);
                swbVar.c = izb.v0;
                return;
            }
            swbVar.m(this);
            swbVar.c = izb.u0;
            return;
        }
        swbVar.c = izb.t0;
    }
}
