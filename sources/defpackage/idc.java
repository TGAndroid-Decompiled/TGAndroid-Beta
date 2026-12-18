package defpackage;
public enum idc extends lfc {
    public idc() {
        super("ScriptDataEscapeStartDash", 20);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        if (qm1Var.m('-')) {
            vccVar.f('-');
            vccVar.a(lfc.Q);
            return;
        }
        vccVar.c = lfc.f;
    }
}
