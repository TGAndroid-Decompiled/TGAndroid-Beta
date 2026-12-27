package defpackage;
public final class po1 implements Runnable {
    public final byte a = 1;
    public final rx1 b;
    public final int c;
    public final vh7 d;

    public po1(rx1 rx1Var, int i, vh7 vh7Var) {
        this.b = rx1Var;
        this.c = i;
        this.d = vh7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vh7 vh7Var = this.d;
        int i = this.c;
        rx1 rx1Var = this.b;
        switch (b) {
            case 0:
                rx1Var.H4 = null;
                vh7Var.k.replies.read_max_id = i;
                return;
            default:
                x51.b0(rx1Var).c(qo6.M0(2131754481, null)).j();
                kq7.w1(i).o0(false);
                rx1Var.lb(vh7Var);
                rx1Var.nb(vh7Var);
                return;
        }
    }

    public po1(rx1 rx1Var, vh7 vh7Var, int i) {
        this.b = rx1Var;
        this.d = vh7Var;
        this.c = i;
    }
}
