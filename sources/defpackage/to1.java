package defpackage;
public final class to1 implements Runnable {
    public final byte a = 1;
    public final wx1 b;
    public final int c;
    public final qh7 d;

    public to1(wx1 wx1Var, int i, qh7 qh7Var) {
        this.b = wx1Var;
        this.c = i;
        this.d = qh7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qh7 qh7Var = this.d;
        int i = this.c;
        wx1 wx1Var = this.b;
        switch (b) {
            case 0:
                wx1Var.H4 = null;
                qh7Var.k.replies.read_max_id = i;
                return;
            default:
                b61.b0(wx1Var).c(uo6.M0(2131754481, null)).j();
                cq7.w1(i).o0(false);
                wx1Var.ib(qh7Var);
                wx1Var.kb(qh7Var);
                return;
        }
    }

    public to1(wx1 wx1Var, qh7 qh7Var, int i) {
        this.b = wx1Var;
        this.d = qh7Var;
        this.c = i;
    }
}
