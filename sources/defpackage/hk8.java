package defpackage;
public final class hk8 implements Runnable {
    public final byte a;
    public final rk8 b;

    public hk8(rk8 rk8Var, byte b) {
        this.a = b;
        this.b = rk8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rk8 rk8Var = this.b;
        switch (b) {
            case 0:
                if (rk8Var.K) {
                    rk8Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                rk8Var.h();
                return;
            default:
                int i = rk8.u0;
                rk8Var.h();
                return;
        }
    }
}
