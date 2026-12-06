package defpackage;
public final class db9 implements Runnable {
    public final byte a;
    public final gb9 b;

    public db9(gb9 gb9Var, byte b) {
        this.a = b;
        this.b = gb9Var;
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
                gb9 gb9Var = this.b;
                ib9 ib9Var = gb9Var.Q;
                try {
                    gb9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                ib9Var.n0 = ib9Var.U.indexOf(gb9Var.e);
                ib9Var.m0 = gb9Var.e;
                ib9Var.invalidate();
                return;
        }
    }
}
