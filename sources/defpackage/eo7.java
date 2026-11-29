package defpackage;
public final class eo7 implements Runnable {
    public final byte a;
    public final qo7 b;
    public final int c;
    public final s67 d;

    public eo7(int i, s67 s67Var, qo7 qo7Var) {
        this.a = (byte) 2;
        this.b = qo7Var;
        this.d = s67Var;
        this.c = i;
    }

    @Override
    public final void run() {
        byte b = this.a;
        int i = this.c;
        s67 s67Var = this.d;
        qo7 qo7Var = this.b;
        switch (b) {
            case 0:
                qo7Var.H0(i, s67Var, true);
                return;
            case 1:
                qo7Var.H0(i, s67Var, false);
                return;
            default:
                hm.g(qo7Var.A0(s67Var));
                d41.b0(qo7Var).k(false).j();
                qo7Var.D0(qo7Var.n0(i, s67Var, "forward", "copy_link"));
                return;
        }
    }

    public eo7(qo7 qo7Var, int i, s67 s67Var, byte b) {
        this.a = b;
        this.b = qo7Var;
        this.c = i;
        this.d = s67Var;
    }
}
