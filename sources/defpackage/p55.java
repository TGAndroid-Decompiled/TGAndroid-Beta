package defpackage;
public final class p55 implements Runnable {
    public final byte a;
    public final r55 b;

    public p55(r55 r55Var, byte b) {
        this.a = b;
        this.b = r55Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        r55 r55Var = this.b;
        switch (b) {
            case 0:
                r55Var.E();
                return;
            default:
                eq3 eq3Var = new eq3(pl4.k(3, "onlySelect", "dialogsType", true));
                eq3Var.H2 = new v44(r55Var, "https://t.me/giftcode/" + r55Var.h, (byte) 6);
                r55Var.e.presentFragment(eq3Var);
                ((s55) r55Var).r.dismiss();
                return;
        }
    }
}
