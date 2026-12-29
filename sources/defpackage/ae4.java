package defpackage;
public final class ae4 implements Runnable {
    public final byte a;
    public final fe4 b;

    public ae4(fe4 fe4Var, byte b) {
        this.a = b;
        this.b = fe4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fe4 fe4Var = this.b;
        switch (b) {
            case 0:
                fe4Var.a0 = false;
                fe4Var.W = true;
                fe4Var.h();
                return;
            default:
                fe4Var.post(new ae4(fe4Var, (byte) 0));
                return;
        }
    }
}
