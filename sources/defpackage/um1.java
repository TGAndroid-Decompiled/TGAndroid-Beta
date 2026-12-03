package defpackage;
public final class um1 implements Runnable {
    public final byte a = 1;
    public final bw1 b;
    public final int c;
    public final s87 d;

    public um1(bw1 bw1Var, int i, s87 s87Var) {
        this.b = bw1Var;
        this.c = i;
        this.d = s87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s87 s87Var = this.d;
        int i = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.D4 = null;
                s87Var.k.replies.read_max_id = i;
                return;
            default:
                b41.b0(bw1Var).c(of6.M0(2131754481, null)).j();
                yg7.s1(i).n0(false);
                bw1Var.ab(s87Var);
                bw1Var.cb(s87Var);
                return;
        }
    }

    public um1(bw1 bw1Var, s87 s87Var, int i) {
        this.b = bw1Var;
        this.d = s87Var;
        this.c = i;
    }
}
