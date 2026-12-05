package defpackage;
public final class ks8 implements Runnable {
    public final byte a;
    public final ms8 b;

    public ks8(ms8 ms8Var, byte b) {
        this.a = b;
        this.b = ms8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ms8 ms8Var = this.b;
        switch (b) {
            case 0:
                rl3 rl3Var = new rl3(tg4.j(3, "onlySelect", "dialogsType", true));
                rl3Var.E2 = new ue8(ms8Var, "https://t.me/giftcode/" + ms8Var.I2, (byte) 9);
                ms8Var.n1.presentFragment(rl3Var);
                ms8Var.dismiss();
                return;
            default:
                zr8 zr8Var = new zr8(ms8Var.n1, nic.t0, null, null, null, ms8Var.H0);
                zr8Var.A2 = true;
                zr8Var.B2 = true;
                zr8Var.T1 = true;
                ms8Var.n1.showDialog(zr8Var);
                return;
        }
    }
}
