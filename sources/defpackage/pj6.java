package defpackage;
public final class pj6 implements Runnable {
    public final byte a;
    public final qj6 b;
    public final uj6 c;

    public pj6(qj6 qj6Var, uj6 uj6Var, byte b) {
        this.a = b;
        this.b = qj6Var;
        this.c = uj6Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        uj6 uj6Var = this.c;
        qj6 qj6Var = this.b;
        switch (b) {
            case 0:
                qj6Var.l(uj6Var, false);
                return;
            default:
                qj6Var.l(uj6Var, false);
                return;
        }
    }
}
