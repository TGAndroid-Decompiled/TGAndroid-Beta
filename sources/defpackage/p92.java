package defpackage;
public final class p92 implements Runnable {
    public final byte a;
    public final ca2 b;

    public p92(ca2 ca2Var, byte b) {
        this.a = b;
        this.b = ca2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ca2 ca2Var = this.b;
        switch (b) {
            case 0:
                ca2Var.d0 = true;
                ca2Var.g0();
                return;
            case 1:
                ca2Var.Y = ca2Var.getMessagesController().M0(Long.valueOf(ca2Var.a0));
                ca2Var.d0();
                return;
            case 2:
                ca2Var.f0(false);
                return;
            case 3:
                ca2Var.d0 = true;
                if (ca2Var.b.length() > 0) {
                    ca2Var.b0(ca2Var.b.getText().toString());
                }
                ca2Var.g0();
                return;
            case 4:
                ca2Var.d0();
                return;
            default:
                ca2Var.f0(true);
                return;
        }
    }
}
