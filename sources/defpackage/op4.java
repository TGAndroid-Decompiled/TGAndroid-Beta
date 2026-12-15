package defpackage;
public final class op4 implements Runnable {
    public final byte a;
    public final up4 b;

    public op4(up4 up4Var, byte b) {
        this.a = b;
        this.b = up4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        up4 up4Var = this.b;
        switch (b) {
            case 0:
                up4Var.t();
                if (up4Var.b.k()) {
                    bm.g3(this, 500L);
                    return;
                }
                return;
            default:
                if (up4Var.b.U()) {
                    bm.g3(this, 1500L);
                    return;
                }
                up4Var.x = false;
                up4Var.q(false);
                up4Var.z = false;
                return;
        }
    }
}
