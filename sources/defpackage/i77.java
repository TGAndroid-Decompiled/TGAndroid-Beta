package defpackage;
public final class i77 implements Runnable {
    public final byte a;
    public final j77 b;

    public i77(j77 j77Var, byte b) {
        this.a = b;
        this.b = j77Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        j77 j77Var = this.b;
        switch (b) {
            case 0:
                if (j77Var.W != -1) {
                    op7.f(j77Var.Y.d0.x).j(j77Var.W);
                    j77Var.W = -1;
                    return;
                }
                return;
            case 1:
                j77Var.Y.i();
                return;
            default:
                if (j77Var.W != -1) {
                    op7.f(j77Var.Y.d0.x).j(j77Var.W);
                    j77Var.W = -1;
                    return;
                }
                return;
        }
    }
}
