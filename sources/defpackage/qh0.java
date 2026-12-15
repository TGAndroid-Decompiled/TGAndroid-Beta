package defpackage;
public final class qh0 implements ph0 {
    public final fua a;

    public qh0(fua fuaVar) {
        this.a = fuaVar;
    }

    @Override
    public final void a(mv2 mv2Var) {
        boolean c = mv2Var.c();
        fua fuaVar = this.a;
        if (c) {
            fuaVar.j(null, fuaVar.E);
            return;
        }
        fv8 fv8Var = fuaVar.u;
        if (fv8Var != null) {
            ((e65) fv8Var.b).onConnectionFailed(mv2Var);
        }
    }
}
