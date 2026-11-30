package defpackage;
public final class gg0 implements fg0 {
    public final jna a;

    public gg0(jna jnaVar) {
        this.a = jnaVar;
    }

    @Override
    public final void a(ft2 ft2Var) {
        boolean c = ft2Var.c();
        jna jnaVar = this.a;
        if (c) {
            jnaVar.j(null, jnaVar.E);
            return;
        }
        t29 t29Var = jnaVar.u;
        if (t29Var != null) {
            ((i15) t29Var.b).onConnectionFailed(ft2Var);
        }
    }
}
