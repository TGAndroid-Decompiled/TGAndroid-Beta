package defpackage;
public final class rg0 implements qg0 {
    public final upa a;

    public rg0(upa upaVar) {
        this.a = upaVar;
    }

    @Override
    public final void a(zt2 zt2Var) {
        boolean c = zt2Var.c();
        upa upaVar = this.a;
        if (c) {
            upaVar.j(null, upaVar.E);
            return;
        }
        nu8 nu8Var = upaVar.u;
        if (nu8Var != null) {
            ((a35) nu8Var.b).onConnectionFailed(zt2Var);
        }
    }
}
