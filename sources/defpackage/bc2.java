package defpackage;
public final class bc2 implements Runnable {
    public final byte a;
    public final oc2 b;

    public bc2(oc2 oc2Var, byte b) {
        this.a = b;
        this.b = oc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oc2 oc2Var = this.b;
        switch (b) {
            case 0:
                de deVar = oc2Var.r;
                if (deVar != null) {
                    deVar.setOnCancelListener(new ht0(oc2Var, (byte) 7));
                    oc2Var.showDialog(oc2Var.r);
                    return;
                }
                return;
            case 1:
                oc2Var.getMessagesController().g3(0, oc2Var.F, true);
                return;
            default:
                oc2Var.getMessagesController().g3(0, oc2Var.F, true);
                return;
        }
    }
}
