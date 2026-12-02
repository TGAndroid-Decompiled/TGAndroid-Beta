package defpackage;
public final class um1 implements Runnable {
    public final byte a = 1;
    public final bw1 b;
    public final int c;
    public final t87 d;

    public um1(bw1 bw1Var, int i, t87 t87Var) {
        this.b = bw1Var;
        this.c = i;
        this.d = t87Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        t87 t87Var = this.d;
        int i = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.D4 = null;
                t87Var.k.replies.read_max_id = i;
                return;
            default:
                b41.b0(bw1Var).c(pf6.M0(2131754481, null)).j();
                zg7.s1(i).n0(false);
                bw1Var.ab(t87Var);
                bw1Var.cb(t87Var);
                return;
        }
    }

    public um1(bw1 bw1Var, t87 t87Var, int i) {
        this.b = bw1Var;
        this.d = t87Var;
        this.c = i;
    }
}
