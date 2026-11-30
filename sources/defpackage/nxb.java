package defpackage;
public enum nxb extends izb {
    public nxb() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        char i = kk1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        swbVar.h(kk1Var.g('-', '<', 0));
                        return;
                    }
                    swbVar.l(this);
                    swbVar.c = izb.a;
                    return;
                }
                swbVar.f(i);
                swbVar.a(izb.V);
                return;
            }
            swbVar.f(i);
            swbVar.a(izb.T);
            return;
        }
        swbVar.m(this);
        kk1Var.a();
        swbVar.f((char) 65533);
    }
}
