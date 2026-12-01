package defpackage;
public final class lq8 implements Runnable {
    public final byte a;
    public final nq8 b;

    public lq8(nq8 nq8Var, byte b) {
        this.a = b;
        this.b = nq8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nq8 nq8Var = this.b;
        switch (b) {
            case 0:
                yk3 yk3Var = new yk3(of4.j(3, "onlySelect", "dialogsType", true));
                yk3Var.E2 = new vc8(nq8Var, "https://t.me/giftcode/" + nq8Var.I2, (byte) 9);
                nq8Var.n1.presentFragment(yk3Var);
                nq8Var.dismiss();
                return;
            default:
                aq8 aq8Var = new aq8(nq8Var.n1, bgc.t0, null, null, null, nq8Var.H0);
                aq8Var.A2 = true;
                aq8Var.B2 = true;
                aq8Var.T1 = true;
                nq8Var.n1.showDialog(aq8Var);
                return;
        }
    }
}
