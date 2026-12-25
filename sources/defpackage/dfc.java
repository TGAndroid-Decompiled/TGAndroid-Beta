package defpackage;
public enum dfc extends hgc {
    public dfc() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        if (mn1Var.k("--")) {
            rdcVar.n.s();
            rdcVar.c = hgc.l0;
        } else if (mn1Var.l("DOCTYPE")) {
            rdcVar.c = hgc.r0;
        } else if (mn1Var.k("[CDATA[")) {
            rdcVar.e();
            rdcVar.c = hgc.H0;
        } else {
            rdcVar.m(this);
            rdcVar.a(hgc.j0);
        }
    }
}
