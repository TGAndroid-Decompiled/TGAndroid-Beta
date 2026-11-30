package defpackage;
public enum gxb extends izb {
    public gxb() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        if (kk1Var.j()) {
            swbVar.l(this);
            swbVar.c = izb.a;
            return;
        }
        char i = kk1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    swbVar.h(kk1Var.g('-', '<', 0));
                    return;
                } else {
                    swbVar.a(izb.O);
                    return;
                }
            }
            swbVar.f('-');
            swbVar.a(izb.M);
            return;
        }
        swbVar.m(this);
        kk1Var.a();
        swbVar.f((char) 65533);
    }
}
