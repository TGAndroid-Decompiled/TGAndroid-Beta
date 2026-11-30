package defpackage;
public final class gg0 implements fg0 {
    public final qoa a;

    public gg0(qoa qoaVar) {
        this.a = qoaVar;
    }

    @Override
    public final void a(gt2 gt2Var) {
        boolean c = gt2Var.c();
        qoa qoaVar = this.a;
        if (c) {
            qoaVar.j(null, qoaVar.E);
            return;
        }
        d39 d39Var = qoaVar.u;
        if (d39Var != null) {
            ((c25) d39Var.b).onConnectionFailed(gt2Var);
        }
    }
}
