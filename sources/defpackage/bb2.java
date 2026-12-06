package defpackage;
public final class bb2 implements Runnable {
    public final byte a;
    public final ob2 b;

    public bb2(ob2 ob2Var, byte b) {
        this.a = b;
        this.b = ob2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ob2 ob2Var = this.b;
        switch (b) {
            case 0:
                ob2Var.d0 = true;
                ob2Var.h0();
                return;
            case 1:
                ob2Var.Y = ob2Var.getMessagesController().M0(Long.valueOf(ob2Var.a0));
                ob2Var.e0();
                return;
            case 2:
                ob2Var.g0(false);
                return;
            case 3:
                ob2Var.d0 = true;
                if (ob2Var.b.length() > 0) {
                    ob2Var.c0(ob2Var.b.getText().toString());
                }
                ob2Var.h0();
                return;
            case 4:
                ob2Var.e0();
                return;
            default:
                ob2Var.g0(true);
                return;
        }
    }
}
