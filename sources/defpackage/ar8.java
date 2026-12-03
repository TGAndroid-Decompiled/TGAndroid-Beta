package defpackage;
public final class ar8 implements Runnable {
    public final byte a;
    public final cr8 b;

    public ar8(cr8 cr8Var, byte b) {
        this.a = b;
        this.b = cr8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        cr8 cr8Var = this.b;
        switch (b) {
            case 0:
                rl3 rl3Var = new rl3(ig4.j(3, "onlySelect", "dialogsType", true));
                rl3Var.E2 = new ld8(cr8Var, "https://t.me/giftcode/" + cr8Var.I2, (byte) 9);
                cr8Var.n1.presentFragment(rl3Var);
                cr8Var.dismiss();
                return;
            default:
                pq8 pq8Var = new pq8(cr8Var.n1, xgc.t0, null, null, null, cr8Var.H0);
                pq8Var.A2 = true;
                pq8Var.B2 = true;
                pq8Var.T1 = true;
                cr8Var.n1.showDialog(pq8Var);
                return;
        }
    }
}
