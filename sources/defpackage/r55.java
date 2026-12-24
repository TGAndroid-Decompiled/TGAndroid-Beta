package defpackage;
public final class r55 implements Runnable {
    public final byte a;
    public final t55 b;

    public r55(t55 t55Var, byte b) {
        this.a = b;
        this.b = t55Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t55 t55Var = this.b;
        switch (b) {
            case 0:
                t55Var.E();
                return;
            default:
                gq3 gq3Var = new gq3(rl4.k(3, "onlySelect", "dialogsType", true));
                gq3Var.H2 = new x44(t55Var, "https://t.me/giftcode/" + t55Var.h, (byte) 6);
                t55Var.e.presentFragment(gq3Var);
                ((u55) t55Var).r.dismiss();
                return;
        }
    }
}
