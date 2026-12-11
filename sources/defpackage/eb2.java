package defpackage;
public final class eb2 implements Runnable {
    public final byte a;
    public final rb2 b;

    public eb2(rb2 rb2Var, byte b) {
        this.a = b;
        this.b = rb2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        rb2 rb2Var = this.b;
        switch (b) {
            case 0:
                rb2Var.d0 = true;
                rb2Var.i0();
                return;
            case 1:
                rb2Var.Y = rb2Var.getMessagesController().M0(Long.valueOf(rb2Var.a0));
                rb2Var.f0();
                return;
            case 2:
                rb2Var.h0(false);
                return;
            case 3:
                rb2Var.d0 = true;
                if (rb2Var.b.length() > 0) {
                    rb2Var.d0(rb2Var.b.getText().toString());
                }
                rb2Var.i0();
                return;
            case 4:
                rb2Var.f0();
                return;
            default:
                rb2Var.h0(true);
                return;
        }
    }
}
