package defpackage;
public final class mm1 implements Runnable {
    public final byte a = 1;
    public final wu1 b;
    public final int c;
    public final z77 d;

    public mm1(wu1 wu1Var, int i, z77 z77Var) {
        this.b = wu1Var;
        this.c = i;
        this.d = z77Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z77 z77Var = this.d;
        int i = this.c;
        wu1 wu1Var = this.b;
        switch (b) {
            case 0:
                wu1Var.H4 = null;
                z77Var.k.replies.read_max_id = i;
                return;
            default:
                j41.b0(wu1Var).c(rf6.M0(2131754481, null)).j();
                gg7.w1(i).o0(false);
                wu1Var.lb(z77Var);
                wu1Var.nb(z77Var);
                return;
        }
    }

    public mm1(wu1 wu1Var, z77 z77Var, int i) {
        this.b = wu1Var;
        this.d = z77Var;
        this.c = i;
    }
}
