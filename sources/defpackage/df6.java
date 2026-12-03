package defpackage;
public final class df6 implements Runnable {
    public final byte a;
    public final qw5 b;
    public final mf6 c;

    public df6(qw5 qw5Var, mf6 mf6Var, byte b) {
        this.a = b;
        this.b = qw5Var;
        this.c = mf6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mf6 mf6Var = this.c;
        qw5 qw5Var = this.b;
        switch (b) {
            case 0:
                qw5Var.run();
                mf6Var.a();
                return;
            default:
                qw5Var.run();
                mf6Var.a();
                return;
        }
    }
}
