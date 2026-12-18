package defpackage;
public final class l45 implements Runnable {
    public final byte a;
    public final n45 b;

    public l45(n45 n45Var, byte b) {
        this.a = b;
        this.b = n45Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        n45 n45Var = this.b;
        switch (b) {
            case 0:
                n45Var.E();
                return;
            default:
                bp3 bp3Var = new bp3(nk4.k(3, "onlySelect", "dialogsType", true));
                bp3Var.H2 = new p34(n45Var, "https://t.me/giftcode/" + n45Var.h, (byte) 6);
                n45Var.e.presentFragment(bp3Var);
                ((o45) n45Var).r.dismiss();
                return;
        }
    }
}
