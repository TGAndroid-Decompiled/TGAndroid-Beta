package defpackage;
public final class sg2 implements Runnable {
    public final byte a;
    public final rh2 b;

    public sg2(rh2 rh2Var, byte b) {
        this.a = b;
        this.b = rh2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rh2 rh2Var = this.b;
        switch (b) {
            case 0:
                rh2Var.u0();
                return;
            default:
                rh2Var.getMessagesController().d3(0, rh2Var.N, true);
                return;
        }
    }
}
