package defpackage;
public enum sxb extends szb {
    public sxb() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        if (il1Var.j()) {
            cxbVar.l(this);
            cxbVar.c = szb.a;
            return;
        }
        char d = il1Var.d();
        qxb qxbVar = szb.L;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        cxbVar.f(d);
                        cxbVar.c = qxbVar;
                        return;
                    }
                    cxbVar.f(d);
                    cxbVar.c = szb.f;
                    return;
                }
                cxbVar.c = szb.O;
                return;
            }
            cxbVar.f(d);
            return;
        }
        cxbVar.m(this);
        cxbVar.f((char) 65533);
        cxbVar.c = qxbVar;
    }
}
