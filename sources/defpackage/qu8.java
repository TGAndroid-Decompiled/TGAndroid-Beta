package defpackage;
public final class qu8 implements Runnable {
    public final byte a;
    public final su8 b;

    public qu8(su8 su8Var, byte b) {
        this.a = b;
        this.b = su8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        su8 su8Var = this.b;
        switch (b) {
            case 0:
                om3 om3Var = new om3(io4.j(3, "onlySelect", "dialogsType", true));
                om3Var.E2 = new pe8(su8Var, "https://t.me/giftcode/" + su8Var.I2, (byte) 11);
                su8Var.n1.presentFragment(om3Var);
                su8Var.dismiss();
                return;
            default:
                eu8 eu8Var = new eu8(su8Var.n1, dlc.t0, null, null, null, su8Var.H0);
                eu8Var.A2 = true;
                eu8Var.B2 = true;
                eu8Var.T1 = true;
                su8Var.n1.showDialog(eu8Var);
                return;
        }
    }
}
