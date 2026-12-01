package defpackage;
public enum szb extends s1c {
    public szb() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        if (wk1Var.j()) {
            czbVar.l(this);
            czbVar.c = s1c.a;
            return;
        }
        char d = wk1Var.d();
        qzb qzbVar = s1c.L;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        czbVar.f(d);
                        czbVar.c = qzbVar;
                        return;
                    }
                    czbVar.f(d);
                    czbVar.c = s1c.f;
                    return;
                }
                czbVar.c = s1c.O;
                return;
            }
            czbVar.f(d);
            return;
        }
        czbVar.m(this);
        czbVar.f((char) 65533);
        czbVar.c = qzbVar;
    }
}
