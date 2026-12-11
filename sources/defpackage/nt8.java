package defpackage;
public final class nt8 implements Runnable {
    public final byte a;
    public final pt8 b;

    public nt8(pt8 pt8Var, byte b) {
        this.a = b;
        this.b = pt8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pt8 pt8Var = this.b;
        switch (b) {
            case 0:
                am3 am3Var = new am3(ah4.j(3, "onlySelect", "dialogsType", true));
                am3Var.E2 = new ld8(pt8Var, "https://t.me/giftcode/" + pt8Var.I2, (byte) 10);
                pt8Var.n1.presentFragment(am3Var);
                pt8Var.dismiss();
                return;
            default:
                bt8 bt8Var = new bt8(pt8Var.n1, djc.t0, null, null, null, pt8Var.H0);
                bt8Var.A2 = true;
                bt8Var.B2 = true;
                bt8Var.T1 = true;
                pt8Var.n1.showDialog(bt8Var);
                return;
        }
    }
}
