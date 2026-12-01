package defpackage;
public final class hm1 implements Runnable {
    public final byte a = 1;
    public final ov1 b;
    public final int c;
    public final a87 d;

    public hm1(ov1 ov1Var, int i, a87 a87Var) {
        this.b = ov1Var;
        this.c = i;
        this.d = a87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a87 a87Var = this.d;
        int i = this.c;
        ov1 ov1Var = this.b;
        switch (b) {
            case 0:
                ov1Var.D4 = null;
                a87Var.k.replies.read_max_id = i;
                return;
            default:
                p31.b0(ov1Var).c(ve6.M0(2131754481, null)).j();
                fg7.s1(i).n0(false);
                ov1Var.Za(a87Var);
                ov1Var.bb(a87Var);
                return;
        }
    }

    public hm1(ov1 ov1Var, a87 a87Var, int i) {
        this.b = ov1Var;
        this.d = a87Var;
        this.c = i;
    }
}
