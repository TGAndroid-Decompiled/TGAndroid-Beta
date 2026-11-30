package defpackage;
public final class mf2 implements Runnable {
    public final byte a;
    public final lg2 b;

    public mf2(lg2 lg2Var, byte b) {
        this.a = b;
        this.b = lg2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        lg2 lg2Var = this.b;
        switch (b) {
            case 0:
                lg2Var.t0();
                return;
            default:
                lg2Var.getMessagesController().e3(0, lg2Var.N, true);
                return;
        }
    }
}
