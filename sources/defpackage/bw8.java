package defpackage;
public final class bw8 implements Runnable {
    public final byte a;
    public final dw8 b;

    public bw8(dw8 dw8Var, byte b) {
        this.a = b;
        this.b = dw8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        dw8 dw8Var = this.b;
        switch (b) {
            case 0:
                an3 an3Var = new an3(sh4.k(3, "onlySelect", "dialogsType", true));
                an3Var.H2 = new ve8(dw8Var, "https://t.me/giftcode/" + dw8Var.L2, (byte) 15);
                dw8Var.q1.presentFragment(an3Var);
                dw8Var.dismiss();
                return;
            default:
                pv8 pv8Var = new pv8(dw8Var.q1, t9f.w0, null, null, null, dw8Var.K0);
                pv8Var.D2 = true;
                pv8Var.E2 = true;
                pv8Var.W1 = true;
                dw8Var.q1.showDialog(pv8Var);
                return;
        }
    }
}
