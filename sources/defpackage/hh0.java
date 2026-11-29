package defpackage;
public final class hh0 implements gh0 {
    public final sna a;

    public hh0(sna snaVar) {
        this.a = snaVar;
    }

    @Override
    public final void a(cu2 cu2Var) {
        boolean c = cu2Var.c();
        sna snaVar = this.a;
        if (c) {
            snaVar.j(null, snaVar.E);
            return;
        }
        e29 e29Var = snaVar.u;
        if (e29Var != null) {
            ((d25) e29Var.b).onConnectionFailed(cu2Var);
        }
    }
}
