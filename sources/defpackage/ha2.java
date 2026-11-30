package defpackage;
public final class ha2 implements Runnable {
    public final byte a;
    public final ua2 b;

    public ha2(ua2 ua2Var, byte b) {
        this.a = b;
        this.b = ua2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ua2 ua2Var = this.b;
        switch (b) {
            case 0:
                hd hdVar = ua2Var.r;
                if (hdVar != null) {
                    hdVar.setOnCancelListener(new cs0(ua2Var, (byte) 6));
                    ua2Var.showDialog(ua2Var.r);
                    return;
                }
                return;
            case 1:
                ua2Var.getMessagesController().e3(0, ua2Var.F, true);
                return;
            default:
                ua2Var.getMessagesController().e3(0, ua2Var.F, true);
                return;
        }
    }
}
