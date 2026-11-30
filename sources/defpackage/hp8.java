package defpackage;
public final class hp8 implements Runnable {
    public final byte a;
    public final jp8 b;

    public hp8(jp8 jp8Var, byte b) {
        this.a = b;
        this.b = jp8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jp8 jp8Var = this.b;
        switch (b) {
            case 0:
                gk3 gk3Var = new gk3(se4.j(3, "onlySelect", "dialogsType", true));
                gk3Var.E2 = new rb8(jp8Var, "https://t.me/giftcode/" + jp8Var.M2, (byte) 9);
                jp8Var.r1.presentFragment(gk3Var);
                jp8Var.dismiss();
                return;
            default:
                wo8 wo8Var = new wo8(jp8Var.r1, wec.t0, null, null, null, jp8Var.J0);
                wo8Var.E2 = true;
                wo8Var.F2 = true;
                wo8Var.X1 = true;
                jp8Var.r1.showDialog(wo8Var);
                return;
        }
    }
}
