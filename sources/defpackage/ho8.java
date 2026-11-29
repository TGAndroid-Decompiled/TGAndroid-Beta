package defpackage;
public final class ho8 implements Runnable {
    public final byte a;
    public final jo8 b;

    public ho8(jo8 jo8Var, byte b) {
        this.a = b;
        this.b = jo8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jo8 jo8Var = this.b;
        switch (b) {
            case 0:
                bl3 bl3Var = new bl3(te4.j(3, "onlySelect", "dialogsType", true));
                bl3Var.E2 = new va8(jo8Var, "https://t.me/giftcode/" + jo8Var.M2, (byte) 9);
                jo8Var.r1.presentFragment(bl3Var);
                jo8Var.dismiss();
                return;
            default:
                wn8 wn8Var = new wn8(jo8Var.r1, aec.t0, null, null, null, jo8Var.J0);
                wn8Var.E2 = true;
                wn8Var.F2 = true;
                wn8Var.X1 = true;
                jo8Var.r1.showDialog(wn8Var);
                return;
        }
    }
}
