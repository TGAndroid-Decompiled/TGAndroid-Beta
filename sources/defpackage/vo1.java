package defpackage;
public final class vo1 implements Runnable {
    public final byte a = 1;
    public final yx1 b;
    public final int c;
    public final fi7 d;

    public vo1(yx1 yx1Var, int i, fi7 fi7Var) {
        this.b = yx1Var;
        this.c = i;
        this.d = fi7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        fi7 fi7Var = this.d;
        int i = this.c;
        yx1 yx1Var = this.b;
        switch (b) {
            case 0:
                yx1Var.H4 = null;
                fi7Var.k.replies.read_max_id = i;
                return;
            default:
                d61.b0(yx1Var).c(xo6.M0(2131754481, null)).j();
                pq7.v1(i).n0(false);
                yx1Var.hb(fi7Var);
                yx1Var.jb(fi7Var);
                return;
        }
    }

    public vo1(yx1 yx1Var, fi7 fi7Var, int i) {
        this.b = yx1Var;
        this.d = fi7Var;
        this.c = i;
    }
}
