package defpackage;
public enum bdc extends lfc {
    public bdc() {
        super("RawtextEndTagOpen", 14);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        if (qm1Var.o()) {
            vccVar.d(false);
            vccVar.c = lfc.I;
            return;
        }
        vccVar.h("</");
        vccVar.c = lfc.e;
    }
}
