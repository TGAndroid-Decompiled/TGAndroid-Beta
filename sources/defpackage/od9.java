package defpackage;
public final class od9 implements Runnable {
    public final byte a;
    public final ud9 b;

    public od9(ud9 ud9Var, byte b) {
        this.a = b;
        this.b = ud9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ud9 ud9Var = this.b;
        switch (b) {
            case 0:
                ud9Var.h0 = true;
                return;
            case 1:
                ud9Var.x();
                return;
            default:
                if (!ud9Var.n0) {
                    i77 i77Var = ud9Var.M;
                    i77Var.getClass();
                    i77Var.R(ud9Var);
                    return;
                }
                return;
        }
    }
}
