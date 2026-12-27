package defpackage;
public final class ij2 implements Runnable {
    public final byte a;
    public final hk2 b;

    public ij2(hk2 hk2Var, byte b) {
        this.a = b;
        this.b = hk2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hk2 hk2Var = this.b;
        switch (b) {
            case 0:
                hk2Var.C0();
                return;
            default:
                hk2Var.getMessagesController().j3(0, hk2Var.Q, true);
                return;
        }
    }
}
