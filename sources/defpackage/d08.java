package defpackage;
public final class d08 implements gc1 {
    public final au4 a;
    public final e08 b;

    public d08(e08 e08Var, au4 au4Var) {
        this.b = e08Var;
        this.a = au4Var;
    }

    @Override
    public final void cancel() {
        e08 e08Var = this.b;
        kt ktVar = e08Var.b;
        au4 au4Var = this.a;
        ktVar.remove(au4Var);
        if (ey5.a(e08Var.c, au4Var)) {
            au4Var.a();
            e08Var.c = null;
        }
        au4Var.b.remove(this);
        rv4 rv4Var = au4Var.c;
        if (rv4Var != null) {
            rv4Var.invoke();
        }
        au4Var.c = null;
    }
}
