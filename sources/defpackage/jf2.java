package defpackage;
public final class jf2 implements Runnable {
    public final byte a;
    public final ig2 b;

    public jf2(ig2 ig2Var, byte b) {
        this.a = b;
        this.b = ig2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ig2 ig2Var = this.b;
        switch (b) {
            case 0:
                ig2Var.B0();
                return;
            default:
                ig2Var.getMessagesController().h3(0, ig2Var.Q, true);
                return;
        }
    }
}
