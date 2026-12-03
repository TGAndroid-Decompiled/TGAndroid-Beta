package defpackage;
public final class di1 implements Runnable {
    public final byte a;
    public final yi1 b;

    public di1(yi1 yi1Var, byte b) {
        this.a = b;
        this.b = yi1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        yi1 yi1Var = this.b;
        switch (b) {
            case 0:
                yi1Var.getClass();
                zt2.v(null, 2131752217, c41.b0(yi1Var), 2131624000, 36);
                return;
            default:
                yi1Var.Y0();
                return;
        }
    }
}
