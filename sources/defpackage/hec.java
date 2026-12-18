package defpackage;
public enum hec extends lfc {
    public hec() {
        super("MarkupDeclarationOpen", 43);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        if (qm1Var.k("--")) {
            vccVar.n.s();
            vccVar.c = lfc.l0;
        } else if (qm1Var.l("DOCTYPE")) {
            vccVar.c = lfc.r0;
        } else if (qm1Var.k("[CDATA[")) {
            vccVar.e();
            vccVar.c = lfc.H0;
        } else {
            vccVar.m(this);
            vccVar.a(lfc.j0);
        }
    }
}
