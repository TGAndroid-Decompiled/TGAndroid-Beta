package defpackage;
public enum ofc extends hgc {
    public ofc() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        boolean j = mn1Var.j();
        cec cecVar = hgc.a;
        if (j) {
            rdcVar.l(this);
            rdcVar.j();
            rdcVar.c = cecVar;
        } else if (mn1Var.n('\t', '\n', '\r', '\f', ' ')) {
            mn1Var.a();
        } else if (mn1Var.m('>')) {
            rdcVar.j();
            rdcVar.a(cecVar);
        } else if (mn1Var.l("PUBLIC")) {
            rdcVar.c = hgc.v0;
        } else if (mn1Var.l("SYSTEM")) {
            rdcVar.c = hgc.B0;
        } else {
            rdcVar.m(this);
            rdcVar.a(hgc.G0);
        }
    }
}
