package defpackage;
public final class vl1 implements Runnable {
    public final byte a = 1;
    public final cv1 b;
    public final int c;
    public final y57 d;

    public vl1(cv1 cv1Var, int i, y57 y57Var) {
        this.b = cv1Var;
        this.c = i;
        this.d = y57Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y57 y57Var = this.d;
        int i = this.c;
        cv1 cv1Var = this.b;
        switch (b) {
            case 0:
                cv1Var.D4 = null;
                y57Var.k.replies.read_max_id = i;
                return;
            default:
                e31.b0(cv1Var).c(sc6.M0(2131754481, null)).j();
                ce7.s1(i).n0(false);
                cv1Var.Za(y57Var);
                cv1Var.bb(y57Var);
                return;
        }
    }

    public vl1(cv1 cv1Var, y57 y57Var, int i) {
        this.b = cv1Var;
        this.d = y57Var;
        this.c = i;
    }
}
