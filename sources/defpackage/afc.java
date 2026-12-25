package defpackage;
public enum afc extends hgc {
    public afc() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        char d = mn1Var.d();
        sec secVar = hgc.a0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                cec cecVar = hgc.a;
                if (d != '>') {
                    if (d != 65535) {
                        rdcVar.m(this);
                        mn1Var.q();
                        rdcVar.c = secVar;
                        return;
                    }
                    rdcVar.l(this);
                    rdcVar.c = cecVar;
                    return;
                }
                rdcVar.k();
                rdcVar.c = cecVar;
                return;
            }
            rdcVar.c = hgc.i0;
            return;
        }
        rdcVar.c = secVar;
    }
}
