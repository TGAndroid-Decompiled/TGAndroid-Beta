package defpackage;
public final class ah2 implements Runnable {
    public final byte a;
    public final zh2 b;

    public ah2(zh2 zh2Var, byte b) {
        this.a = b;
        this.b = zh2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        zh2 zh2Var = this.b;
        switch (b) {
            case 0:
                zh2Var.v0();
                return;
            default:
                zh2Var.getMessagesController().e3(0, zh2Var.N, true);
                return;
        }
    }
}
