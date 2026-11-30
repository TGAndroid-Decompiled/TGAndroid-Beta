package defpackage;
public final class hx4 implements Runnable {
    public final byte a;
    public final jx4 b;

    public hx4(jx4 jx4Var, byte b) {
        this.a = b;
        this.b = jx4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jx4 jx4Var = this.b;
        switch (b) {
            case 0:
                jx4Var.E();
                return;
            default:
                gk3 gk3Var = new gk3(se4.j(3, "onlySelect", "dialogsType", true));
                gk3Var.E2 = new g44(jx4Var, "https://t.me/giftcode/" + jx4Var.h, (byte) 4);
                jx4Var.e.presentFragment(gk3Var);
                ((kx4) jx4Var).r.dismiss();
                return;
        }
    }
}
