package defpackage;
public final class hd9 implements Runnable {
    public final byte a;
    public final kd9 b;

    public hd9(kd9 kd9Var, byte b) {
        this.a = b;
        this.b = kd9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                if (this.b.a.getImageReceiver().y() != null && !this.b.a.getImageReceiver().y().l0 && !this.b.a.getImageReceiver().y().u()) {
                    this.b.a.getImageReceiver().y().start();
                }
                this.b.F = false;
                return;
            default:
                kd9 kd9Var = this.b;
                md9 md9Var = kd9Var.Q;
                try {
                    kd9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                md9Var.n0 = md9Var.U.indexOf(kd9Var.e);
                md9Var.m0 = kd9Var.e;
                md9Var.invalidate();
                return;
        }
    }
}
