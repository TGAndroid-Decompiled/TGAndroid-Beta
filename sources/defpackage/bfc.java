package defpackage;
public enum bfc extends hgc {
    public bfc() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        cec cecVar = hgc.a;
        if (d != '>') {
            if (d != 65535) {
                rdcVar.m(this);
                mn1Var.q();
                rdcVar.c = hgc.a0;
                return;
            }
            rdcVar.l(this);
            rdcVar.c = cecVar;
            return;
        }
        rdcVar.i.l = true;
        rdcVar.k();
        rdcVar.c = cecVar;
    }
}
