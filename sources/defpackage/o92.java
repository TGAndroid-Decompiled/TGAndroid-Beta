package defpackage;
public final class o92 implements Runnable {
    public final byte a;
    public final ba2 b;

    public o92(ba2 ba2Var, byte b) {
        this.a = b;
        this.b = ba2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ba2 ba2Var = this.b;
        switch (b) {
            case 0:
                ba2Var.d0 = true;
                ba2Var.f0();
                return;
            case 1:
                ba2Var.Y = ba2Var.getMessagesController().M0(Long.valueOf(ba2Var.a0));
                ba2Var.c0();
                return;
            case 2:
                ba2Var.e0(false);
                return;
            case 3:
                ba2Var.d0 = true;
                if (ba2Var.b.length() > 0) {
                    ba2Var.a0(ba2Var.b.getText().toString());
                }
                ba2Var.f0();
                return;
            case 4:
                ba2Var.c0();
                return;
            default:
                ba2Var.e0(true);
                return;
        }
    }
}
