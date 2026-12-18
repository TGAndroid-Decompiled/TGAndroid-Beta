package defpackage;
public enum hdc extends lfc {
    public hdc() {
        super("ScriptDataEscapeStart", 19);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        if (qm1Var.m('-')) {
            vccVar.f('-');
            vccVar.a(lfc.N);
            return;
        }
        vccVar.c = lfc.f;
    }
}
