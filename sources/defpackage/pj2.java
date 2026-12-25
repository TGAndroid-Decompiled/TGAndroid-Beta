package defpackage;
public final class pj2 implements Runnable {
    public final byte a;
    public final ok2 b;

    public pj2(ok2 ok2Var, byte b) {
        this.a = b;
        this.b = ok2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ok2 ok2Var = this.b;
        switch (b) {
            case 0:
                ok2Var.C0();
                return;
            default:
                ok2Var.getMessagesController().j3(0, ok2Var.Q, true);
                return;
        }
    }
}
