package defpackage;
public final class cc2 implements Runnable {
    public final byte a;
    public final pc2 b;

    public cc2(pc2 pc2Var, byte b) {
        this.a = b;
        this.b = pc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pc2 pc2Var = this.b;
        switch (b) {
            case 0:
                de deVar = pc2Var.r;
                if (deVar != null) {
                    deVar.setOnCancelListener(new lt0(pc2Var, (byte) 7));
                    pc2Var.showDialog(pc2Var.r);
                    return;
                }
                return;
            case 1:
                pc2Var.getMessagesController().e3(0, pc2Var.F, true);
                return;
            default:
                pc2Var.getMessagesController().e3(0, pc2Var.F, true);
                return;
        }
    }
}
