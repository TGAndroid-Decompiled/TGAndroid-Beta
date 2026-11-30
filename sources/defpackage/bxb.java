package defpackage;
public enum bxb extends izb {
    public bxb() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        if (kk1Var.o()) {
            swbVar.d(false);
            swbVar.c = izb.I;
            return;
        }
        swbVar.h("</");
        swbVar.c = izb.f;
    }
}
