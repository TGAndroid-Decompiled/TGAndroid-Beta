package defpackage;
public final class iu0 implements Runnable {
    public final byte a;
    public final nu0 b;

    public iu0(nu0 nu0Var, byte b) {
        this.a = b;
        this.b = nu0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nu0 nu0Var = this.b;
        switch (b) {
            case 0:
                nu0Var.s0();
                return;
            default:
                nu0Var.getSendMessagesHelper().q0(cqa.b("/start", nu0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
        }
    }
}
