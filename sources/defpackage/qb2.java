package defpackage;
public final class qb2 implements Runnable {
    public final byte a;
    public final dc2 b;

    public qb2(dc2 dc2Var, byte b) {
        this.a = b;
        this.b = dc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dc2 dc2Var = this.b;
        switch (b) {
            case 0:
                qd qdVar = dc2Var.r;
                if (qdVar != null) {
                    qdVar.setOnCancelListener(new bt0(dc2Var, (byte) 7));
                    dc2Var.showDialog(dc2Var.r);
                    return;
                }
                return;
            case 1:
                dc2Var.getMessagesController().e3(0, dc2Var.F, true);
                return;
            default:
                dc2Var.getMessagesController().e3(0, dc2Var.F, true);
                return;
        }
    }
}
