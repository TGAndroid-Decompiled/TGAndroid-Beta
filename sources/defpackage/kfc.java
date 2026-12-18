package defpackage;
public enum kfc extends lfc {
    public kfc() {
        super("EndTagOpen", 8);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        boolean j = qm1Var.j();
        gdc gdcVar = lfc.a;
        if (j) {
            vccVar.l(this);
            vccVar.h("</");
            vccVar.c = gdcVar;
        } else if (qm1Var.o()) {
            vccVar.d(false);
            vccVar.c = lfc.r;
        } else if (qm1Var.m('>')) {
            vccVar.m(this);
            vccVar.a(gdcVar);
        } else {
            vccVar.m(this);
            vccVar.a(lfc.j0);
        }
    }
}
