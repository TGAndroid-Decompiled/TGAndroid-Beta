package defpackage;
public final class l15 implements Runnable {
    public final byte a;
    public final n15 b;

    public l15(n15 n15Var, byte b) {
        this.a = b;
        this.b = n15Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n15 n15Var = this.b;
        switch (b) {
            case 0:
                n15Var.E();
                return;
            default:
                zm3 zm3Var = new zm3(rh4.k(3, "onlySelect", "dialogsType", true));
                zm3Var.H2 = new ix3(n15Var, "https://t.me/giftcode/" + n15Var.h, (byte) 7);
                n15Var.e.presentFragment(zm3Var);
                ((o15) n15Var).r.dismiss();
                return;
        }
    }
}
