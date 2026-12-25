package defpackage;
public enum pfc extends hgc {
    public pfc() {
        super("AfterDoctypePublicKeyword", 54);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '\"') {
                if (d != '\'') {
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
                    rdcVar.m(this);
                    rdcVar.j();
                    rdcVar.c = cecVar;
                    return;
                }
                rdcVar.m(this);
                rdcVar.c = hgc.y0;
                return;
            }
            rdcVar.m(this);
            rdcVar.c = hgc.x0;
            return;
        }
        rdcVar.c = hgc.w0;
    }
}
