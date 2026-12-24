package defpackage;
public final class ge2 implements Runnable {
    public final byte a;
    public final te2 b;

    public ge2(te2 te2Var, byte b) {
        this.a = b;
        this.b = te2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        te2 te2Var = this.b;
        switch (b) {
            case 0:
                ef efVar = te2Var.r;
                if (efVar != null) {
                    efVar.setOnCancelListener(new zu0(te2Var, (byte) 7));
                    te2Var.showDialog(te2Var.r);
                    return;
                }
                return;
            case 1:
                te2Var.getMessagesController().i3(0, te2Var.I, true);
                return;
            default:
                te2Var.getMessagesController().i3(0, te2Var.I, true);
                return;
        }
    }
}
