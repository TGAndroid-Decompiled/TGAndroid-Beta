package defpackage;
public final class jr1 implements Runnable {
    public final byte a;
    public final e10 b;

    public jr1(e10 e10Var, byte b) {
        this.a = b;
        this.b = e10Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        e10 e10Var = this.b;
        switch (b) {
            case 0:
                an.J3(e10Var);
                return;
            default:
                tx8 tx8Var = (tx8) e10Var.j2;
                wf2 wf2Var = tx8Var.n;
                if (wf2Var != null && wf2Var.getDelegate() != null) {
                    tx8Var.n.getDelegate().l1(tx8Var.n, false);
                    return;
                }
                return;
        }
    }
}
