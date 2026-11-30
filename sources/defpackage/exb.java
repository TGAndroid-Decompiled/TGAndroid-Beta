package defpackage;
public enum exb extends izb {
    public exb() {
        super("ScriptDataEscapeStart", 19);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        if (kk1Var.m('-')) {
            swbVar.f('-');
            swbVar.a(izb.K);
            return;
        }
        swbVar.c = izb.f;
    }
}
