package defpackage;
public final class s69 implements Runnable {
    public final byte a;
    public final v69 b;

    public s69(v69 v69Var, byte b) {
        this.a = b;
        this.b = v69Var;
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
                v69 v69Var = this.b;
                x69 x69Var = v69Var.Q;
                try {
                    v69Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                x69Var.n0 = x69Var.U.indexOf(v69Var.e);
                x69Var.m0 = v69Var.e;
                x69Var.invalidate();
                return;
        }
    }
}
