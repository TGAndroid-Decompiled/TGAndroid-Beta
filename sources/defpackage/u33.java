package defpackage;
public final class u33 implements Runnable {
    public final byte a;
    public final v33 b;
    public final qw4 c;

    public u33(v33 v33Var, qw4 qw4Var, byte b) {
        this.a = b;
        this.b = v33Var;
        this.c = qw4Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qw4 qw4Var = this.c;
        v33 v33Var = this.b;
        switch (b) {
            case 0:
                v33Var.e().a(qw4Var);
                return;
            case 1:
                v33Var.e().a(qw4Var);
                return;
            default:
                v33Var.e().a(qw4Var);
                return;
        }
    }
}
