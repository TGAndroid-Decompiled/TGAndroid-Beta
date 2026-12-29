package defpackage;
public final class vd8 implements Runnable {
    public final byte a;
    public final fe8 b;

    public vd8(fe8 fe8Var, byte b) {
        this.a = b;
        this.b = fe8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fe8 fe8Var = this.b;
        switch (b) {
            case 0:
                if (fe8Var.K) {
                    fe8Var.b.invalidate();
                    return;
                }
                return;
            case 1:
                fe8Var.h();
                return;
            default:
                int i = fe8.u0;
                fe8Var.h();
                return;
        }
    }
}
