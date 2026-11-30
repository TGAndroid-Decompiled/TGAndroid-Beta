package defpackage;
public enum uyb extends izb {
    public uyb() {
        super("AfterDoctypePublicIdentifier", 58);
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
                    swbVar.j();
                    swbVar.c = dxbVar;
                    return;
                }
                swbVar.m(this);
                swbVar.c = izb.B0;
                return;
            }
            swbVar.m(this);
            swbVar.c = izb.A0;
            return;
        }
        swbVar.c = izb.x0;
    }
}
