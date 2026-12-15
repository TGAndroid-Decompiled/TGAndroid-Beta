package defpackage;
public final class i05 implements Runnable {
    public final byte a;
    public final k05 b;

    public i05(k05 k05Var, byte b) {
        this.a = b;
        this.b = k05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k05 k05Var = this.b;
        switch (b) {
            case 0:
                k05Var.E();
                return;
            default:
                om3 om3Var = new om3(jo4.j(3, "onlySelect", "dialogsType", true));
                om3Var.E2 = new v64(k05Var, "https://t.me/giftcode/" + k05Var.h, (byte) 5);
                k05Var.e.presentFragment(om3Var);
                ((l05) k05Var).r.dismiss();
                return;
        }
    }
}
