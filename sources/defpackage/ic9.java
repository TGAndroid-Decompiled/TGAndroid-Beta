package defpackage;
public final class ic9 implements Runnable {
    public final byte a;
    public final lc9 b;

    public ic9(lc9 lc9Var, byte b) {
        this.a = b;
        this.b = lc9Var;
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
                lc9 lc9Var = this.b;
                nc9 nc9Var = lc9Var.Q;
                try {
                    lc9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                nc9Var.n0 = nc9Var.U.indexOf(lc9Var.e);
                nc9Var.m0 = lc9Var.e;
                nc9Var.invalidate();
                return;
        }
    }
}
