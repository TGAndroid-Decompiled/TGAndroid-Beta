package defpackage;
public enum qdc extends lfc {
    public qdc() {
        super("ScriptDataDoubleEscaped", 28);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        char i = qm1Var.i();
        if (i != 0) {
            if (i != '-') {
                if (i != '<') {
                    if (i != 65535) {
                        vccVar.h(qm1Var.g('-', '<', 0));
                        return;
                    }
                    vccVar.l(this);
                    vccVar.c = lfc.a;
                    return;
                }
                vccVar.f(i);
                vccVar.a(lfc.Y);
                return;
            }
            vccVar.f(i);
            vccVar.a(lfc.W);
            return;
        }
        vccVar.m(this);
        qm1Var.a();
        vccVar.f((char) 65533);
    }
}
