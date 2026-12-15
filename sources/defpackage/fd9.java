package defpackage;
public final class fd9 implements Runnable {
    public final byte a;
    public final id9 b;

    public fd9(id9 id9Var, byte b) {
        this.a = b;
        this.b = id9Var;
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
                id9 id9Var = this.b;
                kd9 kd9Var = id9Var.Q;
                try {
                    id9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                kd9Var.n0 = kd9Var.U.indexOf(id9Var.e);
                kd9Var.m0 = id9Var.e;
                kd9Var.invalidate();
                return;
        }
    }
}
