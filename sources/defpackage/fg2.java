package defpackage;
public final class fg2 implements Runnable {
    public final byte a;
    public final eh2 b;

    public fg2(eh2 eh2Var, byte b) {
        this.a = b;
        this.b = eh2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        eh2 eh2Var = this.b;
        switch (b) {
            case 0:
                eh2Var.t0();
                return;
            default:
                eh2Var.getMessagesController().e3(0, eh2Var.N, true);
                return;
        }
    }
}
