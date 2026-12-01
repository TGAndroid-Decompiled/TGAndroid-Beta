package defpackage;
public final class n17 implements Runnable {
    public final byte a;
    public final t17 b;
    public final el8 c;

    public n17(t17 t17Var, el8 el8Var, byte b) {
        this.a = b;
        this.b = t17Var;
        this.c = el8Var;
    }

    @Override
    public final void run() {
        exb exbVar;
        byte b = this.a;
        el8 el8Var = this.c;
        t17 t17Var = this.b;
        switch (b) {
            case 0:
                t17Var.p.U(t17Var.f0(el8Var));
                k70 k70Var = t17Var.l;
                if (el8Var.q().a(17)) {
                    exbVar = el8Var.y0();
                } else {
                    exbVar = exb.a;
                }
                k70Var.w(exbVar);
                return;
            default:
                t17Var.p.U(t17Var.f0(el8Var));
                return;
        }
    }
}
