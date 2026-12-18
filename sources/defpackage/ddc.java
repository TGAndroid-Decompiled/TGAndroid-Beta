package defpackage;
public enum ddc extends lfc {
    public ddc() {
        super("ScriptDataLessthanSign", 16);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        char d = qm1Var.d();
        if (d != '!') {
            if (d != '/') {
                vccVar.h("<");
                qm1Var.q();
                vccVar.c = lfc.f;
                return;
            }
            vccVar.e();
            vccVar.c = lfc.K;
            return;
        }
        vccVar.h("<!");
        vccVar.c = lfc.M;
    }
}
