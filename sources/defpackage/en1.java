package defpackage;
public final class en1 implements Runnable {
    public final byte a = 1;
    public final yv1 b;
    public final int c;
    public final xa7 d;

    public en1(yv1 yv1Var, int i, xa7 xa7Var) {
        this.b = yv1Var;
        this.c = i;
        this.d = xa7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        xa7 xa7Var = this.d;
        int i = this.c;
        yv1 yv1Var = this.b;
        switch (b) {
            case 0:
                yv1Var.H4 = null;
                xa7Var.k.replies.read_max_id = i;
                return;
            default:
                u41.b0(yv1Var).c(ki6.M0(2131754481, null)).j();
                gj7.w1(i).o0(false);
                yv1Var.lb(xa7Var);
                yv1Var.nb(xa7Var);
                return;
        }
    }

    public en1(yv1 yv1Var, xa7 xa7Var, int i) {
        this.b = yv1Var;
        this.d = xa7Var;
        this.c = i;
    }
}
