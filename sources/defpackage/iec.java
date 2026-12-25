package defpackage;
public enum iec extends hgc {
    public iec() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        if (mn1Var.o()) {
            rdcVar.e();
            rdcVar.h.append(mn1Var.i());
            rdcVar.h("<" + mn1Var.i());
            rdcVar.a(hgc.U);
        } else if (mn1Var.m('/')) {
            rdcVar.e();
            rdcVar.a(hgc.S);
        } else {
            rdcVar.f('<');
            rdcVar.c = hgc.O;
        }
    }
}
