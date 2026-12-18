package defpackage;
public enum eec extends lfc {
    public eec() {
        super("AfterAttributeValue_quoted", 40);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        wdc wdcVar = lfc.a0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '/') {
                gdc gdcVar = lfc.a;
                if (d != '>') {
                    if (d != 65535) {
                        vccVar.m(this);
                        qm1Var.q();
                        vccVar.c = wdcVar;
                        return;
                    }
                    vccVar.l(this);
                    vccVar.c = gdcVar;
                    return;
                }
                vccVar.k();
                vccVar.c = gdcVar;
                return;
            }
            vccVar.c = lfc.i0;
            return;
        }
        vccVar.c = wdcVar;
    }
}
