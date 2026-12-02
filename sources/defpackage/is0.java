package defpackage;
public final class is0 implements Runnable {
    public final byte a;
    public final os0 b;

    public is0(os0 os0Var, byte b) {
        this.a = b;
        this.b = os0Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        os0 os0Var = this.b;
        switch (b) {
            case 0:
                os0Var.l0();
                return;
            default:
                os0Var.getSendMessagesHelper().q0(bda.b("/start", os0Var.a, null, null, null, false, null, null, null, true, 0, 0, null, false));
                return;
        }
    }
}
