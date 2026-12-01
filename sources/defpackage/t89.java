package defpackage;
public final class t89 implements Runnable {
    public final byte a;
    public final w89 b;

    public t89(w89 w89Var, byte b) {
        this.a = b;
        this.b = w89Var;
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
                w89 w89Var = this.b;
                y89 y89Var = w89Var.Q;
                try {
                    w89Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                y89Var.n0 = y89Var.U.indexOf(w89Var.e);
                y89Var.m0 = w89Var.e;
                y89Var.invalidate();
                return;
        }
    }
}
