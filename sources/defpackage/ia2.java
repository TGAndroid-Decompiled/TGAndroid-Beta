package defpackage;
public final class ia2 implements Runnable {
    public final byte a;
    public final va2 b;

    public ia2(va2 va2Var, byte b) {
        this.a = b;
        this.b = va2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        va2 va2Var = this.b;
        switch (b) {
            case 0:
                id idVar = va2Var.r;
                if (idVar != null) {
                    idVar.setOnCancelListener(new cs0(va2Var, (byte) 6));
                    va2Var.showDialog(va2Var.r);
                    return;
                }
                return;
            case 1:
                va2Var.getMessagesController().e3(0, va2Var.F, true);
                return;
            default:
                va2Var.getMessagesController().e3(0, va2Var.F, true);
                return;
        }
    }
}
