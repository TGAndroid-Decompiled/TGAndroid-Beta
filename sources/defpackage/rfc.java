package defpackage;
public enum rfc extends hgc {
    public rfc() {
        super("DoctypePublicIdentifier_doubleQuoted", 56);
    }

    @Override
    public final void c(rdc rdcVar, mn1 mn1Var) {
        idc idcVar = rdcVar.m;
        char d = mn1Var.d();
        if (d != 0) {
            if (d != '\"') {
                cec cecVar = hgc.a;
                if (d != '>') {
                    if (d != 65535) {
                        idcVar.f.append(d);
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
            rdcVar.c = hgc.z0;
            return;
        }
        rdcVar.m(this);
        idcVar.f.append((char) 65533);
    }
}
