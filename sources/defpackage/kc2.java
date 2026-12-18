package defpackage;
public final class kc2 implements Runnable {
    public final byte a;
    public final xc2 b;

    public kc2(xc2 xc2Var, byte b) {
        this.a = b;
        this.b = xc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xc2 xc2Var = this.b;
        switch (b) {
            case 0:
                xc2Var.g0 = true;
                xc2Var.o0();
                return;
            case 1:
                xc2Var.b0 = xc2Var.getMessagesController().M0(Long.valueOf(xc2Var.d0));
                xc2Var.l0();
                return;
            case 2:
                xc2Var.n0(false);
                return;
            case 3:
                xc2Var.g0 = true;
                if (xc2Var.b.length() > 0) {
                    xc2Var.j0(xc2Var.b.getText().toString());
                }
                xc2Var.o0();
                return;
            case 4:
                xc2Var.l0();
                return;
            default:
                xc2Var.n0(true);
                return;
        }
    }
}
