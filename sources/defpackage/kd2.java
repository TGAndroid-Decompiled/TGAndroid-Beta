package defpackage;
public final class kd2 implements Runnable {
    public final byte a;
    public final xd2 b;

    public kd2(xd2 xd2Var, byte b) {
        this.a = b;
        this.b = xd2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xd2 xd2Var = this.b;
        switch (b) {
            case 0:
                xd2Var.g0 = true;
                xd2Var.p0();
                return;
            case 1:
                xd2Var.b0 = xd2Var.getMessagesController().O0(Long.valueOf(xd2Var.d0));
                xd2Var.m0();
                return;
            case 2:
                xd2Var.o0(false);
                return;
            case 3:
                xd2Var.g0 = true;
                if (xd2Var.b.length() > 0) {
                    xd2Var.j0(xd2Var.b.getText().toString());
                }
                xd2Var.p0();
                return;
            case 4:
                xd2Var.m0();
                return;
            default:
                xd2Var.o0(true);
                return;
        }
    }
}
