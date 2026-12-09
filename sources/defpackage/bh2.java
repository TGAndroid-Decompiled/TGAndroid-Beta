package defpackage;
public final class bh2 implements Runnable {
    public final byte a;
    public final ai2 b;

    public bh2(ai2 ai2Var, byte b) {
        this.a = b;
        this.b = ai2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ai2 ai2Var = this.b;
        switch (b) {
            case 0:
                ai2Var.u0();
                return;
            default:
                ai2Var.getMessagesController().e3(0, ai2Var.N, true);
                return;
        }
    }
}
