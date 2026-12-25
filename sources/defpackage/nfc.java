package defpackage;
public enum nfc extends hgc {
    public nfc() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        idc idcVar = rdcVar.m;
        if (mn1Var.o()) {
            idcVar.e.append(mn1Var.e());
            return;
        }
        char d = mn1Var.d();
        if (d != 0) {
            if (d != ' ') {
                cec cecVar = hgc.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            idcVar.e.append(d);
                            return;
                        }
                    } else {
                        rdcVar.l(this);
                        rdcVar.j();
                        rdcVar.c = cecVar;
                        return;
                    }
                } else {
                    rdcVar.j();
                    rdcVar.c = cecVar;
                    return;
                }
            }
            rdcVar.c = hgc.u0;
            return;
        }
        rdcVar.m(this);
        idcVar.e.append((char) 65533);
    }
}
