package defpackage;
public final class rj2 implements Runnable {
    public final byte a;
    public final qk2 b;

    public rj2(qk2 qk2Var, byte b) {
        this.a = b;
        this.b = qk2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qk2 qk2Var = this.b;
        switch (b) {
            case 0:
                qk2Var.C0();
                return;
            default:
                qk2Var.getMessagesController().i3(0, qk2Var.Q, true);
                return;
        }
    }
}
