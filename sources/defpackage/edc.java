package defpackage;
public enum edc extends lfc {
    public edc() {
        super("ScriptDataEndTagOpen", 17);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        if (qm1Var.o()) {
            vccVar.d(false);
            vccVar.c = lfc.L;
            return;
        }
        vccVar.h("</");
        vccVar.c = lfc.f;
    }
}
