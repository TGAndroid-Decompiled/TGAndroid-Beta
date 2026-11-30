package defpackage;
public final class ot7 implements h46, ua1 {
    public final c46 a;
    public final zq4 b;
    public pt7 c;
    public final qt7 d;

    public ot7(qt7 qt7Var, c46 c46Var, zq4 zq4Var) {
        zq4Var.getClass();
        this.d = qt7Var;
        this.a = c46Var;
        this.b = zq4Var;
        c46Var.a(this);
    }

    @Override
    public final void b(k46 k46Var, a46 a46Var) {
        if (a46Var == a46.ON_START) {
            qt7 qt7Var = this.d;
            ks ksVar = qt7Var.b;
            zq4 zq4Var = this.b;
            ksVar.addLast(zq4Var);
            pt7 pt7Var = new pt7(qt7Var, zq4Var);
            zq4Var.b.add(pt7Var);
            qt7Var.c();
            zq4Var.c = new s03(0, qt7Var, qt7.class, "updateEnabledCallbacks", "updateEnabledCallbacks()V", 0, (byte) 4);
            this.c = pt7Var;
        } else if (a46Var == a46.ON_STOP) {
            pt7 pt7Var2 = this.c;
            if (pt7Var2 != null) {
                pt7Var2.cancel();
            }
        } else if (a46Var == a46.ON_DESTROY) {
            cancel();
        }
    }

    @Override
    public final void cancel() {
        this.a.b(this);
        this.b.b.remove(this);
        pt7 pt7Var = this.c;
        if (pt7Var != null) {
            pt7Var.cancel();
        }
        this.c = null;
    }
}
