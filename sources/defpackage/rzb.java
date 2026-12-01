package defpackage;
public enum rzb extends s1c {
    public rzb() {
        super("ScriptDataEscapedDash", 22);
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
                    czbVar.f(d);
                    czbVar.c = qzbVar;
                    return;
                }
                czbVar.c = s1c.O;
                return;
            }
            czbVar.f(d);
            czbVar.c = s1c.N;
            return;
        }
        czbVar.m(this);
        czbVar.f((char) 65533);
        czbVar.c = qzbVar;
    }
}
