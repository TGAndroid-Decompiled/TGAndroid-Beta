package defpackage;
public enum jdc extends lfc {
    public jdc() {
        super("ScriptDataEscaped", 21);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        if (qm1Var.j()) {
            vccVar.l(this);
            vccVar.c = lfc.a;
            return;
        }
        char i = qm1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    vccVar.h(qm1Var.g('-', '<', 0));
                    return;
                } else {
                    vccVar.a(lfc.R);
                    return;
                }
            }
            vccVar.f('-');
            vccVar.a(lfc.P);
            return;
        }
        vccVar.m(this);
        qm1Var.a();
        vccVar.f((char) 65533);
    }
}
