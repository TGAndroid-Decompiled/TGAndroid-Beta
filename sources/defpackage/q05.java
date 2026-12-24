package defpackage;
public final class q05 implements Runnable {
    public final byte a;
    public final s05 b;

    public q05(s05 s05Var, byte b) {
        this.a = b;
        this.b = s05Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s05 s05Var = this.b;
        switch (b) {
            case 0:
                s05Var.E();
                return;
            default:
                om3 om3Var = new om3(ho4.j(3, "onlySelect", "dialogsType", true));
                om3Var.E2 = new t64(s05Var, "https://t.me/giftcode/" + s05Var.h, (byte) 5);
                s05Var.e.presentFragment(om3Var);
                ((t05) s05Var).r.dismiss();
                return;
        }
    }
}
