package defpackage;
public enum pec extends lfc {
    public pec() {
        super("Doctype", 50);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        qec qecVar = lfc.s0;
        if (d != '\t' && d != '\n' && d != '\f' && d != '\r' && d != ' ') {
            if (d != '>') {
                if (d != 65535) {
                    vccVar.m(this);
                    vccVar.c = qecVar;
                    return;
                }
                vccVar.l(this);
            }
            vccVar.m(this);
            vccVar.m.s();
            vccVar.j();
            vccVar.c = lfc.a;
            return;
        }
        vccVar.c = qecVar;
    }
}
