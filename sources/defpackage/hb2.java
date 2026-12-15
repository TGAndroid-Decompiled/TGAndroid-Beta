package defpackage;
public final class hb2 implements Runnable {
    public final byte a;
    public final ub2 b;

    public hb2(ub2 ub2Var, byte b) {
        this.a = b;
        this.b = ub2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ub2 ub2Var = this.b;
        switch (b) {
            case 0:
                ub2Var.d0 = true;
                ub2Var.i0();
                return;
            case 1:
                ub2Var.Y = ub2Var.getMessagesController().M0(Long.valueOf(ub2Var.a0));
                ub2Var.f0();
                return;
            case 2:
                ub2Var.h0(false);
                return;
            case 3:
                ub2Var.d0 = true;
                if (ub2Var.b.length() > 0) {
                    ub2Var.d0(ub2Var.b.getText().toString());
                }
                ub2Var.i0();
                return;
            case 4:
                ub2Var.f0();
                return;
            default:
                ub2Var.h0(true);
                return;
        }
    }
}
