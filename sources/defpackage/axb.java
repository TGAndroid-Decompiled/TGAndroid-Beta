package defpackage;
public enum axb extends izb {
    public axb() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        if (d != '!') {
            if (d != '/') {
                swbVar.h("<");
                kk1Var.q();
                swbVar.c = izb.f;
                return;
            }
            swbVar.e();
            swbVar.c = izb.H;
            return;
        }
        swbVar.h("<!");
        swbVar.c = izb.J;
    }
}
