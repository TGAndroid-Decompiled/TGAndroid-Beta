package defpackage;
public final class c08 implements gc1 {
    public final zt4 a;
    public final d08 b;

    public c08(d08 d08Var, zt4 zt4Var) {
        this.b = d08Var;
        this.a = zt4Var;
    }

    @Override
    public final void cancel() {
        d08 d08Var = this.b;
        kt ktVar = d08Var.b;
        zt4 zt4Var = this.a;
        ktVar.remove(zt4Var);
        if (dy5.a(d08Var.c, zt4Var)) {
            zt4Var.a();
            d08Var.c = null;
        }
        zt4Var.b.remove(this);
        qv4 qv4Var = zt4Var.c;
        if (qv4Var != null) {
            qv4Var.invoke();
        }
        zt4Var.c = null;
    }
}
