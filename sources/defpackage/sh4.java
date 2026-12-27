package defpackage;
public final class sh4 implements Runnable {
    public final byte a;
    public final xh4 b;

    public sh4(xh4 xh4Var, byte b) {
        this.a = b;
        this.b = xh4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xh4 xh4Var = this.b;
        switch (b) {
            case 0:
                xh4Var.a0 = false;
                xh4Var.W = true;
                xh4Var.h();
                return;
            default:
                xh4Var.post(new sh4(xh4Var, (byte) 0));
                return;
        }
    }
}
