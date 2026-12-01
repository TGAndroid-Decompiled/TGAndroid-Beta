package defpackage;
public final class u89 implements Runnable {
    public final byte a;
    public final y89 b;

    public u89(y89 y89Var, byte b) {
        this.a = b;
        this.b = y89Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                if (this.b.a.getImageReceiver().y() != null && !this.b.a.getImageReceiver().y().l0 && !this.b.a.getImageReceiver().y().t()) {
                    this.b.a.getImageReceiver().y().start();
                }
                this.b.F = false;
                return;
            default:
                y89 y89Var = this.b;
                a99 a99Var = y89Var.Q;
                try {
                    y89Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                a99Var.n0 = a99Var.U.indexOf(y89Var.e);
                a99Var.m0 = y89Var.e;
                a99Var.invalidate();
                return;
        }
    }
}
