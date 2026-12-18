package defpackage;
public enum tdc extends lfc {
    public tdc() {
        super("ScriptDataDoubleEscapedDashDash", 30);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        qdc qdcVar = lfc.V;
        if (d != 0) {
            if (d != '-') {
                if (d != '<') {
                    if (d != '>') {
                        if (d != 65535) {
                            vccVar.f(d);
                            vccVar.c = qdcVar;
                            return;
                        }
                        vccVar.l(this);
                        vccVar.c = lfc.a;
                        return;
                    }
                    vccVar.f(d);
                    vccVar.c = lfc.f;
                    return;
                }
                vccVar.f(d);
                vccVar.c = lfc.Y;
                return;
            }
            vccVar.f(d);
            return;
        }
        vccVar.m(this);
        vccVar.f((char) 65533);
        vccVar.c = qdcVar;
    }
}
