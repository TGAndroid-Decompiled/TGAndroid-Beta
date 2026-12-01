package defpackage;
public final class ja2 implements Runnable {
    public final byte a;
    public final wa2 b;

    public ja2(wa2 wa2Var, byte b) {
        this.a = b;
        this.b = wa2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        wa2 wa2Var = this.b;
        switch (b) {
            case 0:
                wa2Var.d0 = true;
                wa2Var.g0();
                return;
            case 1:
                wa2Var.Y = wa2Var.getMessagesController().M0(Long.valueOf(wa2Var.a0));
                wa2Var.d0();
                return;
            case 2:
                wa2Var.f0(false);
                return;
            case 3:
                wa2Var.d0 = true;
                if (wa2Var.b.length() > 0) {
                    wa2Var.b0(wa2Var.b.getText().toString());
                }
                wa2Var.g0();
                return;
            case 4:
                wa2Var.d0();
                return;
            default:
                wa2Var.f0(true);
                return;
        }
    }
}
