package defpackage;
public enum ayb extends szb {
    public ayb() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(cxb cxbVar, il1 il1Var) {
        char d = il1Var.d();
        xxb xxbVar = szb.S;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        if (d != 65535) {
                            cxbVar.f(d);
                            cxbVar.c = xxbVar;
                            return;
                        }
                        cxbVar.l(this);
                        cxbVar.c = szb.a;
                        return;
                    }
                    cxbVar.f(d);
                    cxbVar.c = szb.f;
                    return;
                }
                cxbVar.f(d);
                cxbVar.c = szb.V;
                return;
            }
            cxbVar.f(d);
            return;
        }
        cxbVar.m(this);
        cxbVar.f((char) 65533);
        cxbVar.c = xxbVar;
    }
}
