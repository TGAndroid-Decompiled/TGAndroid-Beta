package defpackage;
public final class ie9 implements Runnable {
    public final byte a;
    public final le9 b;

    public ie9(le9 le9Var, byte b) {
        this.a = b;
        this.b = le9Var;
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
                le9 le9Var = this.b;
                ne9 ne9Var = le9Var.T;
                try {
                    le9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                ne9Var.q0 = ne9Var.a0.indexOf(le9Var.e);
                ne9Var.p0 = le9Var.e;
                ne9Var.invalidate();
                return;
        }
    }
}
