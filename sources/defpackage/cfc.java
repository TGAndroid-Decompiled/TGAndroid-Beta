package defpackage;
public enum cfc extends lfc {
    public cfc() {
        super("DoctypeSystemIdentifier_doubleQuoted", 62);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        mcc mccVar = vccVar.m;
        char d = qm1Var.d();
        if (d != 0) {
            if (d != '\"') {
                gdc gdcVar = lfc.a;
                if (d != '>') {
                    if (d != 65535) {
                        mccVar.g.append(d);
                        return;
                    }
                    vccVar.l(this);
                    vccVar.j();
                    vccVar.c = gdcVar;
                    return;
                }
                vccVar.m(this);
                vccVar.j();
                vccVar.c = gdcVar;
                return;
            }
            vccVar.c = lfc.F0;
            return;
        }
        vccVar.m(this);
        mccVar.g.append((char) 65533);
    }
}
