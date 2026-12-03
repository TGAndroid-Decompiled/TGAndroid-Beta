package defpackage;
public final class l99 implements Runnable {
    public final byte a;
    public final o99 b;

    public l99(o99 o99Var, byte b) {
        this.a = b;
        this.b = o99Var;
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
                o99 o99Var = this.b;
                q99 q99Var = o99Var.Q;
                try {
                    o99Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                q99Var.n0 = q99Var.U.indexOf(o99Var.e);
                q99Var.m0 = o99Var.e;
                q99Var.invalidate();
                return;
        }
    }
}
