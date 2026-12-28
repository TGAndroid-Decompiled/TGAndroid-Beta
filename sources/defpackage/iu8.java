package defpackage;
public final class iu8 implements Runnable {
    public final byte a;
    public final ku8 b;

    public iu8(ku8 ku8Var, byte b) {
        this.a = b;
        this.b = ku8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ku8 ku8Var = this.b;
        switch (b) {
            case 0:
                zm3 zm3Var = new zm3(rh4.k(3, "onlySelect", "dialogsType", true));
                zm3Var.H2 = new ed8(ku8Var, "https://t.me/giftcode/" + ku8Var.L2, (byte) 14);
                ku8Var.q1.presentFragment(zm3Var);
                ku8Var.dismiss();
                return;
            default:
                xt8 xt8Var = new xt8(ku8Var.q1, b6f.w0, null, null, null, ku8Var.K0);
                xt8Var.D2 = true;
                xt8Var.E2 = true;
                xt8Var.W1 = true;
                ku8Var.q1.showDialog(xt8Var);
                return;
        }
    }
}
