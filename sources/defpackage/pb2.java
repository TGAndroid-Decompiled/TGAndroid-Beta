package defpackage;
public final class pb2 implements Runnable {
    public final byte a;
    public final cc2 b;

    public pb2(cc2 cc2Var, byte b) {
        this.a = b;
        this.b = cc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cc2 cc2Var = this.b;
        switch (b) {
            case 0:
                qd qdVar = cc2Var.r;
                if (qdVar != null) {
                    qdVar.setOnCancelListener(new bt0(cc2Var, (byte) 7));
                    cc2Var.showDialog(cc2Var.r);
                    return;
                }
                return;
            case 1:
                cc2Var.getMessagesController().e3(0, cc2Var.F, true);
                return;
            default:
                cc2Var.getMessagesController().e3(0, cc2Var.F, true);
                return;
        }
    }
}
