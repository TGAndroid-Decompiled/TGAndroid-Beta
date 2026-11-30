package defpackage;
public final class vl1 implements Runnable {
    public final byte a = 1;
    public final cv1 b;
    public final int c;
    public final a77 d;

    public vl1(cv1 cv1Var, int i, a77 a77Var) {
        this.b = cv1Var;
        this.c = i;
        this.d = a77Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a77 a77Var = this.d;
        int i = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.D4 = null;
                a77Var.k.replies.read_max_id = i;
                return;
            default:
                e31.b0(cv1Var).c(xd6.M0(2131754481, null)).j();
                ef7.s1(i).n0(false);
                cv1Var.Za(a77Var);
                cv1Var.bb(a77Var);
                return;
        }
    }

    public vl1(cv1 cv1Var, a77 a77Var, int i) {
        this.b = cv1Var;
        this.d = a77Var;
        this.c = i;
    }
}
