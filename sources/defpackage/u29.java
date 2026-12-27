package defpackage;
public final class u29 implements Runnable {
    public final byte a;
    public final w29 b;

    public u29(w29 w29Var, byte b) {
        this.a = b;
        this.b = w29Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w29 w29Var = this.b;
        switch (b) {
            case 0:
                zp3 zp3Var = new zp3(kl4.k(3, "onlySelect", "dialogsType", true));
                zp3Var.H2 = new il8(w29Var, "https://t.me/giftcode/" + w29Var.L2, (byte) 14);
                w29Var.q1.presentFragment(zp3Var);
                w29Var.dismiss();
                return;
            default:
                j29 j29Var = new j29(w29Var.q1, mfe.w0, null, null, null, w29Var.K0);
                j29Var.D2 = true;
                j29Var.E2 = true;
                j29Var.W1 = true;
                w29Var.q1.showDialog(j29Var);
                return;
        }
    }
}
