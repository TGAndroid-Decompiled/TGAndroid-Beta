package defpackage;
public final class nz7 implements dc1 {
    public final mt4 a;
    public final oz7 b;

    public nz7(oz7 oz7Var, mt4 mt4Var) {
        this.b = oz7Var;
        this.a = mt4Var;
    }

    @Override
    public final void cancel() {
        oz7 oz7Var = this.b;
        jt jtVar = oz7Var.b;
        mt4 mt4Var = this.a;
        jtVar.remove(mt4Var);
        if (hx5.a(oz7Var.c, mt4Var)) {
            mt4Var.a();
            oz7Var.c = null;
        }
        mt4Var.b.remove(this);
        dv4 dv4Var = mt4Var.c;
        if (dv4Var != null) {
            dv4Var.invoke();
        }
        mt4Var.c = null;
    }
}
