package defpackage;
public final class nu8 implements Runnable {
    public final byte a;
    public final pu8 b;

    public nu8(pu8 pu8Var, byte b) {
        this.a = b;
        this.b = pu8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        pu8 pu8Var = this.b;
        switch (b) {
            case 0:
                nm3 nm3Var = new nm3(go4.j(3, "onlySelect", "dialogsType", true));
                nm3Var.E2 = new me8(pu8Var, "https://t.me/giftcode/" + pu8Var.I2, (byte) 11);
                pu8Var.n1.presentFragment(nm3Var);
                pu8Var.dismiss();
                return;
            default:
                bu8 bu8Var = new bu8(pu8Var.n1, wkc.t0, null, null, null, pu8Var.H0);
                bu8Var.A2 = true;
                bu8Var.B2 = true;
                bu8Var.T1 = true;
                pu8Var.n1.showDialog(bu8Var);
                return;
        }
    }
}
