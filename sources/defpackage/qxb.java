package defpackage;
public enum qxb extends izb {
    public qxb() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(swb swbVar, kk1 kk1Var) {
        char d = kk1Var.d();
        nxb nxbVar = izb.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        if (d != 65535) {
                            swbVar.f(d);
                            swbVar.c = nxbVar;
                            return;
                        }
                        swbVar.l(this);
                        swbVar.c = izb.a;
                        return;
                    }
                    swbVar.f(d);
                    swbVar.c = izb.f;
                    return;
                }
                swbVar.f(d);
                swbVar.c = izb.V;
                return;
            }
            swbVar.f(d);
            return;
        }
        swbVar.m(this);
        swbVar.f((char) 65533);
        swbVar.c = nxbVar;
    }
}
