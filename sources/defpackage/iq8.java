package defpackage;
public final class iq8 implements Runnable {
    public final byte a;
    public final kq8 b;

    public iq8(kq8 kq8Var, byte b) {
        this.a = b;
        this.b = kq8Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kq8 kq8Var = this.b;
        switch (b) {
            case 0:
                yk3 yk3Var = new yk3(nf4.j(3, "onlySelect", "dialogsType", true));
                yk3Var.E2 = new sc8(kq8Var, "https://t.me/giftcode/" + kq8Var.I2, (byte) 9);
                kq8Var.n1.presentFragment(yk3Var);
                kq8Var.dismiss();
                return;
            default:
                xp8 xp8Var = new xp8(kq8Var.n1, yfc.t0, null, null, null, kq8Var.H0);
                xp8Var.A2 = true;
                xp8Var.B2 = true;
                xp8Var.T1 = true;
                kq8Var.n1.showDialog(xp8Var);
                return;
        }
    }
}
