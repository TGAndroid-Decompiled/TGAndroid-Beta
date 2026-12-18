package defpackage;
public final class qf implements Runnable {
    public final byte a;
    public final jr7 b;

    public qf(jr7 jr7Var, byte b) {
        this.a = b;
        this.b = jr7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        jr7 jr7Var = this.b;
        switch (b) {
            case 0:
                jr7Var.m(false);
                return;
            case 1:
                jr7Var.m(false);
                return;
            default:
                jr7Var.m(true);
                return;
        }
    }
}
