package defpackage;
public final class q89 implements Runnable {
    public final byte a;
    public final u89 b;

    public q89(u89 u89Var, byte b) {
        this.a = b;
        this.b = u89Var;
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
                u89 u89Var = this.b;
                w89 w89Var = u89Var.Q;
                try {
                    u89Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                w89Var.n0 = w89Var.U.indexOf(u89Var.e);
                w89Var.m0 = u89Var.e;
                w89Var.invalidate();
                return;
        }
    }
}
