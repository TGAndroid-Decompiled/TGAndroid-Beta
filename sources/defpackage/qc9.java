package defpackage;
public final class qc9 implements Runnable {
    public final byte a;
    public final tc9 b;

    public qc9(tc9 tc9Var, byte b) {
        this.a = b;
        this.b = tc9Var;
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
                tc9 tc9Var = this.b;
                vc9 vc9Var = tc9Var.T;
                try {
                    tc9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                vc9Var.q0 = vc9Var.a0.indexOf(tc9Var.e);
                vc9Var.p0 = tc9Var.e;
                vc9Var.invalidate();
                return;
        }
    }
}
