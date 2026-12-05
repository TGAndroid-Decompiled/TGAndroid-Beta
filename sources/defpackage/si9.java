package defpackage;
public final class si9 implements Runnable {
    public final byte a;
    public final ek9 b;

    public si9(ek9 ek9Var, byte b) {
        this.a = b;
        this.b = ek9Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ek9 ek9Var = this.b;
        switch (b) {
            case 0:
                vj9 vj9Var = ek9Var.e;
                if (vj9Var != null) {
                    vj9Var.s(ek9Var.K);
                    return;
                }
                return;
            case 1:
                ek9Var.e.t(uj9.a);
                return;
            case 2:
                ek9Var.e.t(uj9.b);
                return;
            default:
                ek9Var.e.t(uj9.c);
                return;
        }
    }
}
