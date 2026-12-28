package defpackage;
public final class cb2 implements Runnable {
    public final byte a;
    public final nb2 b;

    public cb2(nb2 nb2Var, byte b) {
        this.a = b;
        this.b = nb2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nb2 nb2Var = this.b;
        switch (b) {
            case 0:
                nb2Var.g0 = true;
                nb2Var.q0();
                return;
            case 1:
                nb2Var.b0 = nb2Var.getMessagesController().O0(Long.valueOf(nb2Var.d0));
                nb2Var.n0();
                return;
            case 2:
                nb2Var.p0(false);
                return;
            case 3:
                nb2Var.g0 = true;
                if (nb2Var.b.length() > 0) {
                    nb2Var.k0(nb2Var.b.getText().toString());
                }
                nb2Var.q0();
                return;
            case 4:
                nb2Var.n0();
                return;
            default:
                nb2Var.p0(true);
                return;
        }
    }
}
