package defpackage;
public final class ru8 implements Runnable {
    public final byte a;
    public final tu8 b;

    public ru8(tu8 tu8Var, byte b) {
        this.a = b;
        this.b = tu8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tu8 tu8Var = this.b;
        switch (b) {
            case 0:
                om3 om3Var = new om3(jo4.j(3, "onlySelect", "dialogsType", true));
                om3Var.E2 = new qe8(tu8Var, "https://t.me/giftcode/" + tu8Var.I2, (byte) 11);
                tu8Var.n1.presentFragment(om3Var);
                tu8Var.dismiss();
                return;
            default:
                fu8 fu8Var = new fu8(tu8Var.n1, glc.t0, null, null, null, tu8Var.H0);
                fu8Var.A2 = true;
                fu8Var.B2 = true;
                fu8Var.T1 = true;
                tu8Var.n1.showDialog(fu8Var);
                return;
        }
    }
}
