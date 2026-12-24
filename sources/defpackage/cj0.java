package defpackage;
public final class cj0 implements bj0 {
    public final t3b a;

    public cj0(t3b t3bVar) {
        this.a = t3bVar;
    }

    @Override
    public final void a(vx2 vx2Var) {
        boolean d = vx2Var.d();
        t3b t3bVar = this.a;
        if (d) {
            t3bVar.j(null, t3bVar.E);
            return;
        }
        eg9 eg9Var = t3bVar.u;
        if (eg9Var != null) {
            ((fc5) eg9Var.b).onConnectionFailed(vx2Var);
        }
    }
}
