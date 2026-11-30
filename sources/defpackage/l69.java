package defpackage;
public final class l69 implements Runnable {
    public final byte a;
    public final o69 b;

    public l69(o69 o69Var, byte b) {
        this.a = b;
        this.b = o69Var;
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
                o69 o69Var = this.b;
                q69 q69Var = o69Var.Q;
                try {
                    o69Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                q69Var.n0 = q69Var.U.indexOf(o69Var.e);
                q69Var.m0 = o69Var.e;
                q69Var.invalidate();
                return;
        }
    }
}
