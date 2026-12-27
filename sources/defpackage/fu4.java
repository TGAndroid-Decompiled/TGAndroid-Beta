package defpackage;
public final class fu4 implements Runnable {
    public final byte a;
    public final mu4 b;

    public fu4(mu4 mu4Var, byte b) {
        this.a = b;
        this.b = mu4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mu4 mu4Var = this.b;
        switch (b) {
            case 0:
                mu4Var.t();
                if (mu4Var.b.g()) {
                    an.i3(this, 500L);
                    return;
                }
                return;
            default:
                if (mu4Var.b.A()) {
                    an.i3(this, 1500L);
                    return;
                }
                mu4Var.y = false;
                mu4Var.q(false);
                mu4Var.A = false;
                return;
        }
    }
}
