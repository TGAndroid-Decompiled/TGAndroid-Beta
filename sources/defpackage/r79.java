package defpackage;
public final class r79 implements Runnable {
    public final byte a;
    public final u79 b;

    public r79(u79 u79Var, byte b) {
        this.a = b;
        this.b = u79Var;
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
                u79 u79Var = this.b;
                w79 w79Var = u79Var.Q;
                try {
                    u79Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                w79Var.n0 = w79Var.U.indexOf(u79Var.e);
                w79Var.m0 = u79Var.e;
                w79Var.invalidate();
                return;
        }
    }
}
