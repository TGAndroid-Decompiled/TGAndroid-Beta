package defpackage;
public enum gzb extends izb {
    public gzb() {
        super("TagOpen", 7);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        char i = kk1Var.i();
        if (i != '!') {
            if (i != '/') {
                if (i != '?') {
                    if (kk1Var.o()) {
                        swbVar.d(true);
                        swbVar.c = izb.r;
                        return;
                    }
                    swbVar.m(this);
                    swbVar.f('<');
                    swbVar.c = izb.a;
                    return;
                }
                swbVar.a(izb.g0);
                return;
            }
            swbVar.a(izb.n);
            return;
        }
        swbVar.a(izb.h0);
    }
}
