package defpackage;
public enum ifc extends hgc {
    public ifc() {
        super("CommentEnd", 48);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        hdc hdcVar = rdcVar.n;
        char d = mn1Var.d();
        gfc gfcVar = hgc.n0;
        if (d != 0) {
            if (d != '!') {
                if (d != '-') {
                    cec cecVar = hgc.a;
                    if (d != '>') {
                        if (d != 65535) {
                            rdcVar.m(this);
                            StringBuilder sb = hdcVar.e;
                            sb.append("--");
                            sb.append(d);
                            rdcVar.c = gfcVar;
                            return;
                        }
                        rdcVar.l(this);
                        rdcVar.i();
                        rdcVar.c = cecVar;
                        return;
                    }
                    rdcVar.i();
                    rdcVar.c = cecVar;
                    return;
                }
                rdcVar.m(this);
                hdcVar.e.append('-');
                return;
            }
            rdcVar.m(this);
            rdcVar.c = hgc.q0;
            return;
        }
        rdcVar.m(this);
        StringBuilder sb2 = hdcVar.e;
        sb2.append("--");
        sb2.append((char) 65533);
        rdcVar.c = gfcVar;
    }
}
