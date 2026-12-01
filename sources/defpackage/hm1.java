package defpackage;
public final class hm1 implements Runnable {
    public final byte a = 1;
    public final ov1 b;
    public final int c;
    public final z77 d;

    public hm1(ov1 ov1Var, int i, z77 z77Var) {
        this.b = ov1Var;
        this.c = i;
        this.d = z77Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z77 z77Var = this.d;
        int i = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.D4 = null;
                z77Var.k.replies.read_max_id = i;
                return;
            default:
                p31.b0(ov1Var).c(ue6.M0(2131754481, null)).j();
                fg7.s1(i).n0(false);
                ov1Var.Za(z77Var);
                ov1Var.bb(z77Var);
                return;
        }
    }

    public hm1(ov1 ov1Var, z77 z77Var, int i) {
        this.b = ov1Var;
        this.d = z77Var;
        this.c = i;
    }
}
