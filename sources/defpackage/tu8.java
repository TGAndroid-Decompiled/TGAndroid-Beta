package defpackage;
public final class tu8 implements Runnable {
    public final byte a;
    public final vu8 b;

    public tu8(vu8 vu8Var, byte b) {
        this.a = b;
        this.b = vu8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vu8 vu8Var = this.b;
        switch (b) {
            case 0:
                om3 om3Var = new om3(jo4.j(3, "onlySelect", "dialogsType", true));
                om3Var.E2 = new se8(vu8Var, "https://t.me/giftcode/" + vu8Var.I2, (byte) 11);
                vu8Var.n1.presentFragment(om3Var);
                vu8Var.dismiss();
                return;
            default:
                hu8 hu8Var = new hu8(vu8Var.n1, ilc.t0, null, null, null, vu8Var.H0);
                hu8Var.A2 = true;
                hu8Var.B2 = true;
                hu8Var.T1 = true;
                vu8Var.n1.showDialog(hu8Var);
                return;
        }
    }
}
