package defpackage;
public enum fxb extends izb {
    public fxb() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        if (kk1Var.m('-')) {
            swbVar.f('-');
            swbVar.a(izb.N);
            return;
        }
        swbVar.c = izb.f;
    }
}
