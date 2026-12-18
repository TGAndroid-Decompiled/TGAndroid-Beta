package defpackage;
public enum fec extends lfc {
    public fec() {
        super("SelfClosingStartTag", 41);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        gdc gdcVar = lfc.a;
        if (d != '>') {
            if (d != 65535) {
                vccVar.m(this);
                qm1Var.q();
                vccVar.c = lfc.a0;
                return;
            }
            vccVar.l(this);
            vccVar.c = gdcVar;
            return;
        }
        vccVar.i.l = true;
        vccVar.k();
        vccVar.c = gdcVar;
    }
}
