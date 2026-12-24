package defpackage;
public final class ld2 implements Runnable {
    public final byte a;
    public final yd2 b;

    public ld2(yd2 yd2Var, byte b) {
        this.a = b;
        this.b = yd2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yd2 yd2Var = this.b;
        switch (b) {
            case 0:
                yd2Var.g0 = true;
                yd2Var.p0();
                return;
            case 1:
                yd2Var.b0 = yd2Var.getMessagesController().N0(Long.valueOf(yd2Var.d0));
                yd2Var.m0();
                return;
            case 2:
                yd2Var.o0(false);
                return;
            case 3:
                yd2Var.g0 = true;
                if (yd2Var.b.length() > 0) {
                    yd2Var.j0(yd2Var.b.getText().toString());
                }
                yd2Var.p0();
                return;
            case 4:
                yd2Var.m0();
                return;
            default:
                yd2Var.o0(true);
                return;
        }
    }
}
