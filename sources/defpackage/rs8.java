package defpackage;
public final class rs8 implements Runnable {
    public final byte a;
    public final ts8 b;

    public rs8(ts8 ts8Var, byte b) {
        this.a = b;
        this.b = ts8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ts8 ts8Var = this.b;
        switch (b) {
            case 0:
                xl3 xl3Var = new xl3(xg4.j(3, "onlySelect", "dialogsType", true));
                xl3Var.E2 = new bf8(ts8Var, "https://t.me/giftcode/" + ts8Var.I2, (byte) 9);
                ts8Var.n1.presentFragment(xl3Var);
                ts8Var.dismiss();
                return;
            default:
                gs8 gs8Var = new gs8(ts8Var.n1, uic.t0, null, null, null, ts8Var.H0);
                gs8Var.A2 = true;
                gs8Var.B2 = true;
                gs8Var.T1 = true;
                ts8Var.n1.showDialog(gs8Var);
                return;
        }
    }
}
