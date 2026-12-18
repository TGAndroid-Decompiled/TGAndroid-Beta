package defpackage;
public final class ck9 implements Runnable {
    public final byte a;
    public final fk9 b;

    public ck9(fk9 fk9Var, byte b) {
        this.a = b;
        this.b = fk9Var;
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
                fk9 fk9Var = this.b;
                hk9 hk9Var = fk9Var.T;
                try {
                    fk9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                hk9Var.q0 = hk9Var.a0.indexOf(fk9Var.e);
                hk9Var.p0 = fk9Var.e;
                hk9Var.invalidate();
                return;
        }
    }
}
