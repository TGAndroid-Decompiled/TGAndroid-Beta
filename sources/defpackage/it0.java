package defpackage;
public final class it0 implements Runnable {
    public final byte a;
    public final nt0 b;

    public it0(nt0 nt0Var, byte b) {
        this.a = b;
        this.b = nt0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nt0 nt0Var = this.b;
        switch (b) {
            case 0:
                nt0Var.s0();
                return;
            default:
                nt0Var.getSendMessagesHelper().q0(loa.b("/start", nt0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
        }
    }
}
