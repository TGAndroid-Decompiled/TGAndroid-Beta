package defpackage;
public final class kw8 implements Runnable {
    public final byte a;
    public final mw8 b;

    public kw8(mw8 mw8Var, byte b) {
        this.a = b;
        this.b = mw8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mw8 mw8Var = this.b;
        switch (b) {
            case 0:
                om3 om3Var = new om3(ho4.j(3, "onlySelect", "dialogsType", true));
                om3Var.E2 = new if8(mw8Var, "https://t.me/giftcode/" + mw8Var.I2, (byte) 12);
                mw8Var.n1.presentFragment(om3Var);
                mw8Var.dismiss();
                return;
            default:
                yv8 yv8Var = new yv8(mw8Var.n1, znc.t0, null, null, null, mw8Var.H0);
                yv8Var.A2 = true;
                yv8Var.B2 = true;
                yv8Var.T1 = true;
                mw8Var.n1.showDialog(yv8Var);
                return;
        }
    }
}
