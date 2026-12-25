package defpackage;
public enum ffc extends hgc {
    public ffc() {
        super("CommentStartDash", 45);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        hdc hdcVar = rdcVar.n;
        char d = mn1Var.d();
        gfc gfcVar = hgc.n0;
        if (d != 0) {
            if (d != '-') {
                cec cecVar = hgc.a;
                if (d != '>') {
                    if (d != 65535) {
                        hdcVar.e.append(d);
                        rdcVar.c = gfcVar;
                        return;
                    }
                    rdcVar.l(this);
                    rdcVar.i();
                    rdcVar.c = cecVar;
                    return;
                }
                rdcVar.m(this);
                rdcVar.i();
                rdcVar.c = cecVar;
                return;
            }
            rdcVar.c = hgc.m0;
            return;
        }
        rdcVar.m(this);
        hdcVar.e.append((char) 65533);
        rdcVar.c = gfcVar;
    }
}
