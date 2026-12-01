package defpackage;
public enum tzb extends s1c {
    public tzb() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(czb czbVar, wk1 wk1Var) {
        if (wk1Var.o()) {
            czbVar.e();
            czbVar.h.append(wk1Var.i());
            czbVar.h("<" + wk1Var.i());
            czbVar.a(s1c.R);
        } else if (wk1Var.m('/')) {
            czbVar.e();
            czbVar.a(s1c.P);
        } else {
            czbVar.f('<');
            czbVar.c = s1c.L;
        }
    }
}
