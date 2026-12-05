package defpackage;
public final class ua9 implements Runnable {
    public final byte a;
    public final xa9 b;

    public ua9(xa9 xa9Var, byte b) {
        this.a = b;
        this.b = xa9Var;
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
                xa9 xa9Var = this.b;
                za9 za9Var = xa9Var.Q;
                try {
                    xa9Var.performHapticFeedback(0);
                } catch (Exception unused) {
                }
                za9Var.n0 = za9Var.U.indexOf(xa9Var.e);
                za9Var.m0 = xa9Var.e;
                za9Var.invalidate();
                return;
        }
    }
}
