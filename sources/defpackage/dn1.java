package defpackage;
public final class dn1 implements Runnable {
    public final byte a = 1;
    public final hw1 b;
    public final int c;
    public final ca7 d;

    public dn1(hw1 hw1Var, int i, ca7 ca7Var) {
        this.b = hw1Var;
        this.c = i;
        this.d = ca7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ca7 ca7Var = this.d;
        int i = this.c;
        hw1 hw1Var = this.b;
        switch (b) {
            case 0:
                hw1Var.D4 = null;
                ca7Var.k.replies.read_max_id = i;
                return;
            default:
                m41.b0(hw1Var).c(jh6.M0(2131754481, null)).j();
                li7.s1(i).n0(false);
                hw1Var.bb(ca7Var);
                hw1Var.db(ca7Var);
                return;
        }
    }

    public dn1(hw1 hw1Var, ca7 ca7Var, int i) {
        this.b = hw1Var;
        this.d = ca7Var;
        this.c = i;
    }
}
