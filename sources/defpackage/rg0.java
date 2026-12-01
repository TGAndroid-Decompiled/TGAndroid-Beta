package defpackage;
public final class rg0 implements qg0 {
    public final xpa a;

    public rg0(xpa xpaVar) {
        this.a = xpaVar;
    }

    @Override
    public final void a(zt2 zt2Var) {
        boolean c = zt2Var.c();
        xpa xpaVar = this.a;
        if (c) {
            xpaVar.j(null, xpaVar.E);
            return;
        }
        qu8 qu8Var = xpaVar.u;
        if (qu8Var != null) {
            ((b35) qu8Var.b).onConnectionFailed(zt2Var);
        }
    }
}
