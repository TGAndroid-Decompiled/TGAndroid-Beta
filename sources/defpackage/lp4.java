package defpackage;
public final class lp4 implements Runnable {
    public final byte a;
    public final rp4 b;

    public lp4(rp4 rp4Var, byte b) {
        this.a = b;
        this.b = rp4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rp4 rp4Var = this.b;
        switch (b) {
            case 0:
                rp4Var.t();
                if (rp4Var.b.k()) {
                    bm.g3(this, 500L);
                    return;
                }
                return;
            default:
                if (rp4Var.b.U()) {
                    bm.g3(this, 1500L);
                    return;
                }
                rp4Var.x = false;
                rp4Var.q(false);
                rp4Var.z = false;
                return;
        }
    }
}
