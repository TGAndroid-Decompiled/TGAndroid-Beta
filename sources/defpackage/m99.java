package defpackage;
public final class m99 implements Runnable {
    public final byte a;
    public final p99 b;

    public m99(p99 p99Var, byte b) {
        this.a = b;
        this.b = p99Var;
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
                p99 p99Var = this.b;
                r99 r99Var = p99Var.Q;
                try {
                    p99Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                r99Var.n0 = r99Var.U.indexOf(p99Var.e);
                r99Var.m0 = p99Var.e;
                r99Var.invalidate();
                return;
        }
    }
}
