package defpackage;
public enum gec extends hgc {
    public gec() {
        super("ScriptDataEscapedDash", 22);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        if (mn1Var.j()) {
            rdcVar.l(this);
            rdcVar.c = hgc.a;
            return;
        }
        char d = mn1Var.d();
        fec fecVar = hgc.O;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    rdcVar.f(d);
                    rdcVar.c = fecVar;
                    return;
                }
                rdcVar.c = hgc.R;
                return;
            }
            rdcVar.f(d);
            rdcVar.c = hgc.Q;
            return;
        }
        rdcVar.m(this);
        rdcVar.f((char) 65533);
        rdcVar.c = fecVar;
    }
}
