package defpackage;
public final class eb2 implements Runnable {
    public final byte a;
    public final rb2 b;

    public eb2(rb2 rb2Var, byte b) {
        this.a = b;
        this.b = rb2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rb2 rb2Var = this.b;
        switch (b) {
            case 0:
                ie ieVar = rb2Var.r;
                if (ieVar != null) {
                    ieVar.setOnCancelListener(new dt0(rb2Var, (byte) 6));
                    rb2Var.showDialog(rb2Var.r);
                    return;
                }
                return;
            case 1:
                rb2Var.getMessagesController().f3(0, rb2Var.F, true);
                return;
            default:
                rb2Var.getMessagesController().f3(0, rb2Var.F, true);
                return;
        }
    }
}
