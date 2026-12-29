package defpackage;
public final class bq7 implements Runnable {
    public final byte a;
    public final hq7 b;

    public bq7(hq7 hq7Var, byte b) {
        this.a = b;
        this.b = hq7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        hq7 hq7Var = this.b;
        switch (b) {
            case 0:
                hq7Var.dismiss();
                return;
            case 1:
                hq7Var.X0(true, false);
                return;
            default:
                hq7Var.X0(true, false);
                return;
        }
    }
}
