package defpackage;
public final class cb2 implements Runnable {
    public final byte a;
    public final pb2 b;

    public cb2(pb2 pb2Var, byte b) {
        this.a = b;
        this.b = pb2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pb2 pb2Var = this.b;
        switch (b) {
            case 0:
                hd hdVar = pb2Var.r;
                if (hdVar != null) {
                    hdVar.setOnCancelListener(new os0(pb2Var, (byte) 7));
                    pb2Var.showDialog(pb2Var.r);
                    return;
                }
                return;
            case 1:
                pb2Var.getMessagesController().e3(0, pb2Var.F, true);
                return;
            default:
                pb2Var.getMessagesController().e3(0, pb2Var.F, true);
                return;
        }
    }
}
