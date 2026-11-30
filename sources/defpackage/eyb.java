package defpackage;
public enum eyb extends izb {
    public eyb() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        if (kk1Var.k("--")) {
            swbVar.n.s();
            swbVar.c = izb.i0;
        } else if (kk1Var.l("DOCTYPE")) {
            swbVar.c = izb.o0;
        } else if (kk1Var.k("[CDATA[")) {
            swbVar.e();
            swbVar.c = izb.E0;
        } else {
            swbVar.m(this);
            swbVar.a(izb.g0);
        }
    }
}
