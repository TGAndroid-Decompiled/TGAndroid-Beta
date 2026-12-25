package defpackage;
public enum mfc extends hgc {
    public mfc() {
        super("BeforeDoctypeName", 51);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        idc idcVar = rdcVar.m;
        boolean o = mn1Var.o();
        nfc nfcVar = hgc.t0;
        if (o) {
            idcVar.s();
            rdcVar.c = nfcVar;
            return;
        }
        char d = mn1Var.d();
        if (d != 0) {
            if (d != ' ') {
                if (d != 65535) {
                    if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                        idcVar.s();
                        idcVar.e.append(d);
                        rdcVar.c = nfcVar;
                        return;
                    }
                    return;
                }
                rdcVar.l(this);
                idcVar.s();
                rdcVar.j();
                rdcVar.c = hgc.a;
                return;
            }
            return;
        }
        rdcVar.m(this);
        idcVar.s();
        idcVar.e.append((char) 65533);
        rdcVar.c = nfcVar;
    }
}
