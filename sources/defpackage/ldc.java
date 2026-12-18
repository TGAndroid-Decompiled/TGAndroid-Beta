package defpackage;
public enum ldc extends lfc {
    public ldc() {
        super("ScriptDataEscapedDashDash", 23);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        if (qm1Var.j()) {
            vccVar.l(this);
            vccVar.c = lfc.a;
            return;
        }
        char d = qm1Var.d();
        jdc jdcVar = lfc.O;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        vccVar.f(d);
                        vccVar.c = jdcVar;
                        return;
                    }
                    vccVar.f(d);
                    vccVar.c = lfc.f;
                    return;
                }
                vccVar.c = lfc.R;
                return;
            }
            vccVar.f(d);
            return;
        }
        vccVar.m(this);
        vccVar.f((char) 65533);
        vccVar.c = jdcVar;
    }
}
