package defpackage;
public enum ndc extends lfc {
    public ndc() {
        super("ScriptDataEscapedEndTagOpen", 25);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        if (qm1Var.o()) {
            vccVar.d(false);
            qcc qccVar = vccVar.i;
            char i = qm1Var.i();
            qccVar.getClass();
            qccVar.y(String.valueOf(i));
            vccVar.h.append(qm1Var.i());
            vccVar.a(lfc.T);
            return;
        }
        vccVar.h("</");
        vccVar.c = lfc.O;
    }
}
