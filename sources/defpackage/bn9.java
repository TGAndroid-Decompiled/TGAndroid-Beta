package defpackage;
public final class bn9 implements Runnable {
    public final byte a;
    public final fn9 b;

    public bn9(fn9 fn9Var, byte b) {
        this.a = b;
        this.b = fn9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fn9 fn9Var = this.b;
        switch (b) {
            case 0:
                xm9 xm9Var = fn9Var.d;
                if (!xm9Var.m.isEmpty()) {
                    xm9Var.m.clear();
                    xm9Var.s();
                    return;
                }
                return;
            case 1:
                xm9 xm9Var2 = fn9Var.d;
                if (!xm9Var2.n.isEmpty()) {
                    xm9Var2.n.clear();
                    xm9Var2.s();
                    return;
                }
                return;
            case 2:
                xm9 xm9Var3 = fn9Var.d;
                if (!xm9Var3.o.isEmpty()) {
                    xm9Var3.o.clear();
                    xm9Var3.s();
                    return;
                }
                return;
            case 3:
                fn9Var.d.x(wm9.b);
                return;
            case 4:
                fn9Var.d.x(wm9.d);
                return;
            case 5:
                fn9Var.d.x(wm9.e);
                return;
            default:
                ka5 ka5Var = fn9Var.e;
                if (ka5Var != null && !ka5Var.g && !ka5Var.i) {
                    ka5Var.f();
                }
                cn9 cn9Var = fn9Var.h;
                if (cn9Var != null) {
                    cn9Var.run();
                    return;
                }
                return;
        }
    }
}
