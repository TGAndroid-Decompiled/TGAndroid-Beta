package defpackage;
public final class fd2 implements Runnable {
    public final byte a;
    public final sd2 b;

    public fd2(sd2 sd2Var, byte b) {
        this.a = b;
        this.b = sd2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        sd2 sd2Var = this.b;
        switch (b) {
            case 0:
                ee eeVar = sd2Var.r;
                if (eeVar != null) {
                    eeVar.setOnCancelListener(new zt0(sd2Var, (byte) 7));
                    sd2Var.showDialog(sd2Var.r);
                    return;
                }
                return;
            case 1:
                sd2Var.getMessagesController().e3(0, sd2Var.I, true);
                return;
            default:
                sd2Var.getMessagesController().e3(0, sd2Var.I, true);
                return;
        }
    }
}
