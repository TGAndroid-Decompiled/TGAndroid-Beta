package defpackage;
public final class ni2 implements Runnable {
    public final byte a;
    public final mj2 b;

    public ni2(mj2 mj2Var, byte b) {
        this.a = b;
        this.b = mj2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mj2 mj2Var = this.b;
        switch (b) {
            case 0:
                mj2Var.C0();
                return;
            default:
                mj2Var.getMessagesController().e3(0, mj2Var.Q, true);
                return;
        }
    }
}
