package defpackage;
public final class f08 implements gc1 {
    public final au4 a;
    public final g08 b;

    public f08(g08 g08Var, au4 au4Var) {
        this.b = g08Var;
        this.a = au4Var;
    }

    @Override
    public final void cancel() {
        g08 g08Var = this.b;
        kt ktVar = g08Var.b;
        au4 au4Var = this.a;
        ktVar.remove(au4Var);
        if (gy5.a(g08Var.c, au4Var)) {
            au4Var.a();
            g08Var.c = null;
        }
        au4Var.b.remove(this);
        tv4 tv4Var = au4Var.c;
        if (tv4Var != null) {
            tv4Var.invoke();
        }
        au4Var.c = null;
    }
}
