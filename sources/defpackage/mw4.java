package defpackage;
public final class mw4 implements Runnable {
    public final byte a;
    public final ow4 b;

    public mw4(ow4 ow4Var, byte b) {
        this.a = b;
        this.b = ow4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ow4 ow4Var = this.b;
        switch (b) {
            case 0:
                ow4Var.E();
                return;
            default:
                dk3 dk3Var = new dk3(me4.j(3, "onlySelect", "dialogsType", true));
                dk3Var.E2 = new d44(ow4Var, "https://t.me/giftcode/" + ow4Var.h, (byte) 4);
                ow4Var.e.presentFragment(dk3Var);
                ((pw4) ow4Var).r.dismiss();
                return;
        }
    }
}
