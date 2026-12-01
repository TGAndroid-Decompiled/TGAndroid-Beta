package defpackage;
public final class rg0 implements qg0 {
    public final ypa a;

    public rg0(ypa ypaVar) {
        this.a = ypaVar;
    }

    @Override
    public final void a(zt2 zt2Var) {
        boolean c = zt2Var.c();
        ypa ypaVar = this.a;
        if (c) {
            ypaVar.j(null, ypaVar.E);
            return;
        }
        ru8 ru8Var = ypaVar.u;
        if (ru8Var != null) {
            ((a35) ru8Var.b).onConnectionFailed(zt2Var);
        }
    }
}
