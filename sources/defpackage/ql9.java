package defpackage;
public final class ql9 implements Runnable {
    public final byte a;
    public final tl9 b;

    public ql9(tl9 tl9Var, byte b) {
        this.a = b;
        this.b = tl9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                if (this.b.a.getImageReceiver().x() != null && !this.b.a.getImageReceiver().x().m0 && !this.b.a.getImageReceiver().x().u()) {
                    this.b.a.getImageReceiver().x().start();
                }
                this.b.I = false;
                return;
            default:
                tl9 tl9Var = this.b;
                vl9 vl9Var = tl9Var.T;
                try {
                    tl9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                vl9Var.q0 = vl9Var.a0.indexOf(tl9Var.e);
                vl9Var.p0 = tl9Var.e;
                vl9Var.invalidate();
                return;
        }
    }
}
