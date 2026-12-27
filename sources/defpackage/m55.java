package defpackage;
public final class m55 implements Runnable {
    public final byte a;
    public final o55 b;

    public m55(o55 o55Var, byte b) {
        this.a = b;
        this.b = o55Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o55 o55Var = this.b;
        switch (b) {
            case 0:
                o55Var.E();
                return;
            default:
                zp3 zp3Var = new zp3(kl4.k(3, "onlySelect", "dialogsType", true));
                zp3Var.H2 = new j04(o55Var, "https://t.me/giftcode/" + o55Var.h, (byte) 7);
                o55Var.e.presentFragment(zp3Var);
                ((p55) o55Var).r.dismiss();
                return;
        }
    }
}
