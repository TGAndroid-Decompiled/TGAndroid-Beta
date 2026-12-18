package defpackage;
public final class ct9 implements Runnable {
    public final byte a;
    public final gt9 b;

    public ct9(gt9 gt9Var, byte b) {
        this.a = b;
        this.b = gt9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        gt9 gt9Var = this.b;
        switch (b) {
            case 0:
                ys9 ys9Var = gt9Var.c;
                if (!ys9Var.l.isEmpty()) {
                    ys9Var.l.clear();
                    ys9Var.r();
                    return;
                }
                return;
            case 1:
                ys9 ys9Var2 = gt9Var.c;
                if (!ys9Var2.m.isEmpty()) {
                    ys9Var2.m.clear();
                    ys9Var2.r();
                    return;
                }
                return;
            case 2:
                ys9 ys9Var3 = gt9Var.c;
                if (!ys9Var3.n.isEmpty()) {
                    ys9Var3.n.clear();
                    ys9Var3.r();
                    return;
                }
                return;
            case 3:
                gt9Var.c.w(xs9.b);
                return;
            case 4:
                gt9Var.c.w(xs9.d);
                return;
            default:
                gt9Var.c.w(xs9.e);
                return;
        }
    }
}
