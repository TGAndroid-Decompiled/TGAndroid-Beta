package defpackage;
public final class ub2 implements Runnable {
    public final byte a;
    public final hc2 b;

    public ub2(hc2 hc2Var, byte b) {
        this.a = b;
        this.b = hc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hc2 hc2Var = this.b;
        switch (b) {
            case 0:
                wd wdVar = hc2Var.r;
                if (wdVar != null) {
                    wdVar.setOnCancelListener(new gt0(hc2Var, (byte) 7));
                    hc2Var.showDialog(hc2Var.r);
                    return;
                }
                return;
            case 1:
                hc2Var.getMessagesController().e3(0, hc2Var.F, true);
                return;
            default:
                hc2Var.getMessagesController().e3(0, hc2Var.F, true);
                return;
        }
    }
}
