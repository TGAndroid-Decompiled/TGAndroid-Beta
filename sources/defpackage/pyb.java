package defpackage;
public enum pyb extends izb {
    public pyb() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        boolean j = kk1Var.j();
        dxb dxbVar = izb.a;
        if (j) {
            swbVar.l(this);
            swbVar.j();
            swbVar.c = dxbVar;
        } else if (kk1Var.n('\t', '\n', '\r', '\f', ' ')) {
            kk1Var.a();
        } else if (kk1Var.m('>')) {
            swbVar.j();
            swbVar.a(dxbVar);
        } else if (kk1Var.l("PUBLIC")) {
            swbVar.c = izb.s0;
        } else if (kk1Var.l("SYSTEM")) {
            swbVar.c = izb.y0;
        } else {
            swbVar.m(this);
            swbVar.a(izb.D0);
        }
    }
}
