package defpackage;
public final class m15 implements Runnable {
    public final byte a;
    public final o15 b;

    public m15(o15 o15Var, byte b) {
        this.a = b;
        this.b = o15Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        o15 o15Var = this.b;
        switch (b) {
            case 0:
                o15Var.E();
                return;
            default:
                an3 an3Var = new an3(sh4.k(3, "onlySelect", "dialogsType", true));
                an3Var.H2 = new jx3(o15Var, "https://t.me/giftcode/" + o15Var.h, (byte) 7);
                o15Var.e.presentFragment(an3Var);
                ((p15) o15Var).r.dismiss();
                return;
        }
    }
}
