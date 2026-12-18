package defpackage;
public enum kdc extends lfc {
    public kdc() {
        super("ScriptDataEscapedDash", 22);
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
                    vccVar.f(d);
                    vccVar.c = jdcVar;
                    return;
                }
                vccVar.c = lfc.R;
                return;
            }
            vccVar.f(d);
            vccVar.c = lfc.Q;
            return;
        }
        vccVar.m(this);
        vccVar.f((char) 65533);
        vccVar.c = jdcVar;
    }
}
