package defpackage;
public enum udc extends lfc {
    public udc() {
        super("ScriptDataDoubleEscapedLessthanSign", 31);
    }

    @Override
    public final void c(vcc vccVar, qm1 qm1Var) {
        if (qm1Var.m('/')) {
            vccVar.f('/');
            vccVar.e();
            vccVar.a(lfc.Z);
            return;
        }
        vccVar.c = lfc.V;
    }
}
