package defpackage;
public final class tg2 implements Runnable {
    public final byte a;
    public final sh2 b;

    public tg2(sh2 sh2Var, byte b) {
        this.a = b;
        this.b = sh2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sh2 sh2Var = this.b;
        switch (b) {
            case 0:
                sh2Var.u0();
                return;
            default:
                sh2Var.getMessagesController().e3(0, sh2Var.N, true);
                return;
        }
    }
}
