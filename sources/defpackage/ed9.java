package defpackage;
public final class ed9 implements Runnable {
    public final byte a;
    public final hd9 b;

    public ed9(hd9 hd9Var, byte b) {
        this.a = b;
        this.b = hd9Var;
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
                hd9 hd9Var = this.b;
                jd9 jd9Var = hd9Var.Q;
                try {
                    hd9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                jd9Var.n0 = jd9Var.U.indexOf(hd9Var.e);
                jd9Var.m0 = hd9Var.e;
                jd9Var.invalidate();
                return;
        }
    }
}
