package defpackage;
public final class hu0 implements Runnable {
    public final byte a;
    public final mu0 b;

    public hu0(mu0 mu0Var, byte b) {
        this.a = b;
        this.b = mu0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mu0 mu0Var = this.b;
        switch (b) {
            case 0:
                mu0Var.s0();
                return;
            default:
                mu0Var.getSendMessagesHelper().q0(cpa.b("/start", mu0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
        }
    }
}
