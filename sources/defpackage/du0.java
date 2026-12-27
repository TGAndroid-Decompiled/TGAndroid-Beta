package defpackage;
public final class du0 implements Runnable {
    public final byte a;
    public final iu0 b;

    public du0(iu0 iu0Var, byte b) {
        this.a = b;
        this.b = iu0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        iu0 iu0Var = this.b;
        switch (b) {
            case 0:
                iu0Var.t0();
                return;
            default:
                iu0Var.getSendMessagesHelper().q0(upa.b("/start", iu0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
        }
    }
}
