package defpackage;
public final class ig2 implements Runnable {
    public final byte a;
    public final hh2 b;

    public ig2(hh2 hh2Var, byte b) {
        this.a = b;
        this.b = hh2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hh2 hh2Var = this.b;
        switch (b) {
            case 0:
                hh2Var.u0();
                return;
            default:
                hh2Var.getMessagesController().f3(0, hh2Var.N, true);
                return;
        }
    }
}
