package defpackage;
public enum sec extends lfc {
    public sec() {
        super("AfterDoctypeName", 53);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        boolean j = qm1Var.j();
        gdc gdcVar = lfc.a;
        if (j) {
            vccVar.l(this);
            vccVar.j();
            vccVar.c = gdcVar;
        } else if (qm1Var.n('\t', '\n', '\r', '\f', ' ')) {
            qm1Var.a();
        } else if (qm1Var.m('>')) {
            vccVar.j();
            vccVar.a(gdcVar);
        } else if (qm1Var.l("PUBLIC")) {
            vccVar.c = lfc.v0;
        } else if (qm1Var.l("SYSTEM")) {
            vccVar.c = lfc.B0;
        } else {
            vccVar.m(this);
            vccVar.a(lfc.G0);
        }
    }
}
