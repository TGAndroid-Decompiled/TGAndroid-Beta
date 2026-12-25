package defpackage;
public enum hfc extends hgc {
    public hfc() {
        super("CommentEndDash", 47);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        hdc hdcVar = rdcVar.n;
        char d = mn1Var.d();
        gfc gfcVar = hgc.n0;
        if (d != 0) {
            if (d != '-') {
                if (d != 65535) {
                    StringBuilder sb = hdcVar.e;
                    sb.append('-');
                    sb.append(d);
                    rdcVar.c = gfcVar;
                    return;
                }
                rdcVar.l(this);
                rdcVar.i();
                rdcVar.c = hgc.a;
                return;
            }
            rdcVar.c = hgc.p0;
            return;
        }
        rdcVar.m(this);
        StringBuilder sb2 = hdcVar.e;
        sb2.append('-');
        sb2.append((char) 65533);
        rdcVar.c = gfcVar;
    }
}
