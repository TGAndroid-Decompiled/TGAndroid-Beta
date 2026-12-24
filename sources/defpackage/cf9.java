package defpackage;
public final class cf9 implements Runnable {
    public final byte a;
    public final ff9 b;

    public cf9(ff9 ff9Var, byte b) {
        this.a = b;
        this.b = ff9Var;
    }

    @Override
    public final void run() {
        switch (this.a) {
            case 0:
                if (this.b.a.getImageReceiver().x() != null && !this.b.a.getImageReceiver().x().j0 && !this.b.a.getImageReceiver().x().u()) {
                    this.b.a.getImageReceiver().x().start();
                }
                this.b.F = false;
                return;
            default:
                ff9 ff9Var = this.b;
                hf9 hf9Var = ff9Var.Q;
                try {
                    ff9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                hf9Var.n0 = hf9Var.U.indexOf(ff9Var.e);
                hf9Var.m0 = ff9Var.e;
                hf9Var.invalidate();
                return;
        }
    }
}
