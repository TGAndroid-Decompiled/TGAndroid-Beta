package defpackage;
public final class tu9 implements Runnable {
    public final byte a;
    public final xu9 b;

    public tu9(xu9 xu9Var, byte b) {
        this.a = b;
        this.b = xu9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xu9 xu9Var = this.b;
        switch (b) {
            case 0:
                pu9 pu9Var = xu9Var.d;
                if (!pu9Var.l.isEmpty()) {
                    pu9Var.l.clear();
                    pu9Var.r();
                    return;
                }
                return;
            case 1:
                pu9 pu9Var2 = xu9Var.d;
                if (!pu9Var2.m.isEmpty()) {
                    pu9Var2.m.clear();
                    pu9Var2.r();
                    return;
                }
                return;
            case 2:
                pu9 pu9Var3 = xu9Var.d;
                if (!pu9Var3.n.isEmpty()) {
                    pu9Var3.n.clear();
                    pu9Var3.r();
                    return;
                }
                return;
            case 3:
                xu9Var.d.w(ou9.b);
                return;
            case 4:
                xu9Var.d.w(ou9.d);
                return;
            case 5:
                xu9Var.d.w(ou9.e);
                return;
            default:
                te5 te5Var = xu9Var.e;
                if (te5Var != null && !te5Var.g && !te5Var.i) {
                    te5Var.f();
                }
                uu9 uu9Var = xu9Var.h;
                if (uu9Var != null) {
                    uu9Var.run();
                    return;
                }
                return;
        }
    }
}
