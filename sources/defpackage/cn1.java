package defpackage;
public final class cn1 implements Runnable {
    public final byte a = 1;
    public final gw1 b;
    public final int c;
    public final xa7 d;

    public cn1(gw1 gw1Var, int i, xa7 xa7Var) {
        this.b = gw1Var;
        this.c = i;
        this.d = xa7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xa7 xa7Var = this.d;
        int i = this.c;
        gw1 gw1Var = this.b;
        switch (b) {
            case 0:
                gw1Var.D4 = null;
                xa7Var.k.replies.read_max_id = i;
                return;
            default:
                m41.b0(gw1Var).c(fi6.M0(2131754481, null)).j();
                ij7.s1(i).n0(false);
                gw1Var.Xa(xa7Var);
                gw1Var.Za(xa7Var);
                return;
        }
    }

    public cn1(gw1 gw1Var, xa7 xa7Var, int i) {
        this.b = gw1Var;
        this.d = xa7Var;
        this.c = i;
    }
}
