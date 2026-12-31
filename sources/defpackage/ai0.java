package defpackage;
public final class ai0 implements zh0 {
    public final pna a;

    public ai0(pna pnaVar) {
        this.a = pnaVar;
    }

    @Override
    public final void a(gt2 gt2Var) {
        boolean d = gt2Var.d();
        pna pnaVar = this.a;
        if (d) {
            pnaVar.j(null, pnaVar.E);
            return;
        }
        ina inaVar = pnaVar.u;
        if (inaVar != null) {
            ((d55) inaVar.b).onConnectionFailed(gt2Var);
        }
    }
}
