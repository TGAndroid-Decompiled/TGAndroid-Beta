package defpackage;
public final class l19 implements Runnable {
    public final byte a;
    public final n19 b;

    public l19(n19 n19Var, byte b) {
        this.a = b;
        this.b = n19Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n19 n19Var = this.b;
        switch (b) {
            case 0:
                bp3 bp3Var = new bp3(nk4.k(3, "onlySelect", "dialogsType", true));
                bp3Var.H2 = new kk8(n19Var, "https://t.me/giftcode/" + n19Var.L2, (byte) 12);
                n19Var.q1.presentFragment(bp3Var);
                n19Var.dismiss();
                return;
            default:
                z09 z09Var = new z09(n19Var.q1, ztc.w0, null, null, null, n19Var.K0);
                z09Var.D2 = true;
                z09Var.E2 = true;
                z09Var.W1 = true;
                n19Var.q1.showDialog(z09Var);
                return;
        }
    }
}
