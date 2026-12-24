package defpackage;
public final class mp4 implements Runnable {
    public final byte a;
    public final tp4 b;

    public mp4(tp4 tp4Var, byte b) {
        this.a = b;
        this.b = tp4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tp4 tp4Var = this.b;
        switch (b) {
            case 0:
                tp4Var.t();
                if (tp4Var.b.i()) {
                    bm.h3(this, 500L);
                    return;
                }
                return;
            default:
                if (tp4Var.b.F()) {
                    bm.h3(this, 1500L);
                    return;
                }
                tp4Var.x = false;
                tp4Var.q(false);
                tp4Var.z = false;
                return;
        }
    }
}
