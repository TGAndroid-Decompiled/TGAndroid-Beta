package defpackage;
public final class vm1 implements Runnable {
    public final byte a = 1;
    public final bw1 b;
    public final int c;
    public final e97 d;

    public vm1(bw1 bw1Var, int i, e97 e97Var) {
        this.b = bw1Var;
        this.c = i;
        this.d = e97Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e97 e97Var = this.d;
        int i = this.c;
        bw1 bw1Var = this.b;
        switch (b) {
            case 0:
                bw1Var.D4 = null;
                e97Var.k.replies.read_max_id = i;
                return;
            default:
                c41.b0(bw1Var).c(ag6.M0(2131754481, null)).j();
                kh7.s1(i).n0(false);
                bw1Var.ab(e97Var);
                bw1Var.cb(e97Var);
                return;
        }
    }

    public vm1(bw1 bw1Var, e97 e97Var, int i) {
        this.b = bw1Var;
        this.d = e97Var;
        this.c = i;
    }
}
