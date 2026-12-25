package defpackage;
public enum lfc extends hgc {
    public lfc() {
        super("Doctype", 50);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        mfc mfcVar = hgc.s0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    rdcVar.m(this);
                    rdcVar.c = mfcVar;
                    return;
                }
                rdcVar.l(this);
            }
            rdcVar.m(this);
            rdcVar.m.s();
            rdcVar.j();
            rdcVar.c = hgc.a;
            return;
        }
        rdcVar.c = mfcVar;
    }
}
