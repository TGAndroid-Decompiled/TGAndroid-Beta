package defpackage;
public enum mdc extends lfc {
    public mdc() {
        super("ScriptDataEscapedLessthanSign", 24);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        if (qm1Var.o()) {
            vccVar.e();
            vccVar.h.append(qm1Var.i());
            vccVar.h("<" + qm1Var.i());
            vccVar.a(lfc.U);
        } else if (qm1Var.m('/')) {
            vccVar.e();
            vccVar.a(lfc.S);
        } else {
            vccVar.f('<');
            vccVar.c = lfc.O;
        }
    }
}
