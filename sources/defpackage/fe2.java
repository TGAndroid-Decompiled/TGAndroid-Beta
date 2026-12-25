package defpackage;
public final class fe2 implements Runnable {
    public final byte a;
    public final se2 b;

    public fe2(se2 se2Var, byte b) {
        this.a = b;
        this.b = se2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        se2 se2Var = this.b;
        switch (b) {
            case 0:
                ef efVar = se2Var.r;
                if (efVar != null) {
                    efVar.setOnCancelListener(new yu0(se2Var, (byte) 7));
                    se2Var.showDialog(se2Var.r);
                    return;
                }
                return;
            case 1:
                se2Var.getMessagesController().j3(0, se2Var.I, true);
                return;
            default:
                se2Var.getMessagesController().j3(0, se2Var.I, true);
                return;
        }
    }
}
