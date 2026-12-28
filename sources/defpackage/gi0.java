package defpackage;
public final class gi0 implements fi0 {
    public final nsa a;

    public gi0(nsa nsaVar) {
        this.a = nsaVar;
    }

    @Override
    public final void a(vu2 vu2Var) {
        boolean d = vu2Var.d();
        nsa nsaVar = this.a;
        if (d) {
            nsaVar.j(null, nsaVar.E);
            return;
        }
        x6b x6bVar = nsaVar.u;
        if (x6bVar != null) {
            ((x75) x6bVar.b).onConnectionFailed(vu2Var);
        }
    }
}
