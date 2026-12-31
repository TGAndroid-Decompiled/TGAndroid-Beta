package defpackage;
public final class qa2 implements Runnable {
    public final byte a;
    public final wa2 b;

    public qa2(wa2 wa2Var, byte b) {
        this.a = b;
        this.b = wa2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wa2 wa2Var = this.b;
        switch (b) {
            case 0:
                wa2Var.getMessagesController().h3(0, wa2Var.I, true);
                return;
            case 1:
                wa2Var.getMessagesController().h3(0, wa2Var.I, true);
                return;
            default:
                bf bfVar = wa2Var.r;
                if (bfVar != null) {
                    bfVar.setOnCancelListener(new kt0(wa2Var, (byte) 7));
                    wa2Var.showDialog(wa2Var.r);
                    return;
                }
                return;
        }
    }
}
