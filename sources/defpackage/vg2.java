package defpackage;
public final class vg2 implements Runnable {
    public final byte a;
    public final uh2 b;

    public vg2(uh2 uh2Var, byte b) {
        this.a = b;
        this.b = uh2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uh2 uh2Var = this.b;
        switch (b) {
            case 0:
                uh2Var.C0();
                return;
            default:
                uh2Var.getMessagesController().j3(0, uh2Var.Q, true);
                return;
        }
    }
}
