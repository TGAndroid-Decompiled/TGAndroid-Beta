package defpackage;
public enum rec extends lfc {
    public rec() {
        super("DoctypeName", 52);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        mcc mccVar = vccVar.m;
        if (qm1Var.o()) {
            mccVar.e.append(qm1Var.e());
            return;
        }
        char d = qm1Var.d();
        if (d != 0) {
            if (d != ' ') {
                gdc gdcVar = lfc.a;
                if (d != '>') {
                    if (d != 65535) {
                        if (d != '\t' && d != '\n' && d != '\f' && d != '\r') {
                            mccVar.e.append(d);
                            return;
                        }
                    } else {
                        vccVar.l(this);
                        vccVar.j();
                        vccVar.c = gdcVar;
                        return;
                    }
                } else {
                    vccVar.j();
                    vccVar.c = gdcVar;
                    return;
                }
            }
            vccVar.c = lfc.u0;
            return;
        }
        vccVar.m(this);
        mccVar.e.append((char) 65533);
    }
}
