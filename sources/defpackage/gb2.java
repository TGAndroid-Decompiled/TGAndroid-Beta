package defpackage;
public final class gb2 implements Runnable {
    public final byte a;
    public final tb2 b;

    public gb2(tb2 tb2Var, byte b) {
        this.a = b;
        this.b = tb2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tb2 tb2Var = this.b;
        switch (b) {
            case 0:
                tb2Var.d0 = true;
                tb2Var.h0();
                return;
            case 1:
                tb2Var.Y = tb2Var.getMessagesController().M0(Long.valueOf(tb2Var.a0));
                tb2Var.e0();
                return;
            case 2:
                tb2Var.g0(false);
                return;
            case 3:
                tb2Var.d0 = true;
                if (tb2Var.b.length() > 0) {
                    tb2Var.c0(tb2Var.b.getText().toString());
                }
                tb2Var.h0();
                return;
            case 4:
                tb2Var.e0();
                return;
            default:
                tb2Var.g0(true);
                return;
        }
    }
}
