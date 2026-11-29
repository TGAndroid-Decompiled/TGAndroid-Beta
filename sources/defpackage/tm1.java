package defpackage;
public final class tm1 implements Runnable {
    public final byte a = 1;
    public final zv1 b;
    public final int c;
    public final s67 d;

    public tm1(zv1 zv1Var, int i, s67 s67Var) {
        this.b = zv1Var;
        this.c = i;
        this.d = s67Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        s67 s67Var = this.d;
        int i = this.c;
        zv1 zv1Var = this.b;
        switch (b) {
            case 0:
                zv1Var.D4 = null;
                s67Var.k.replies.read_max_id = i;
                return;
            default:
                d41.b0(zv1Var).c(nd6.M0(2131754481, null)).j();
                ye7.t1(i).n0(false);
                zv1Var.ab(s67Var);
                zv1Var.cb(s67Var);
                return;
        }
    }

    public tm1(zv1 zv1Var, s67 s67Var, int i) {
        this.b = zv1Var;
        this.d = s67Var;
        this.c = i;
    }
}
