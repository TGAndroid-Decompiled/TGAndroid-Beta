package defpackage;
public final class q72 implements Runnable {
    public final byte a;
    public final b82 b;

    public q72(b82 b82Var, byte b) {
        this.a = b;
        this.b = b82Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        b82 b82Var = this.b;
        switch (b) {
            case 0:
                b82 b82Var2 = this.b;
                b82Var2.L(true, 2147483646, 0, 0L, false);
                x77 x77Var = b82Var2.P;
                if (x77Var != null) {
                    x77Var.f(false);
                    b82Var2.P = null;
                    return;
                }
                return;
            case 1:
                b82 b82Var3 = this.b;
                b82Var3.L(false, 0, 0, 0L, false);
                x77 x77Var2 = b82Var3.P;
                if (x77Var2 != null) {
                    x77Var2.f(true);
                    b82Var3.P = null;
                    return;
                }
                return;
            case 2:
                if (!pdc.h(b82Var.n).p()) {
                    new an8(b82Var.b.Z1, b82Var.getContext(), b82Var.n, 43, true).show();
                    return;
                }
                return;
            case 3:
                cl9 cl9Var = b82Var.s;
                if (cl9Var != null) {
                    cl9Var.setSendEnabled(b82Var.r.L3());
                    return;
                }
                return;
            default:
                b82Var.e0();
                return;
        }
    }
}
