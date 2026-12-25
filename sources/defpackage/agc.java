package defpackage;
public enum agc extends hgc {
    public agc() {
        super("AfterDoctypeSystemIdentifier", 64);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            cec cecVar = hgc.a;
            if (d != '>') {
                if (d != 65535) {
                    rdcVar.m(this);
                    rdcVar.c = hgc.G0;
                    return;
                }
                rdcVar.l(this);
                rdcVar.j();
                rdcVar.c = cecVar;
                return;
            }
            rdcVar.j();
            rdcVar.c = cecVar;
        }
    }
}
