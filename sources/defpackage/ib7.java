package defpackage;
public final class ib7 implements Runnable {
    public final byte a;
    public final qb7 b;

    public ib7(qb7 qb7Var, byte b) {
        this.a = b;
        this.b = qb7Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qb7 qb7Var = this.b;
        switch (b) {
            case 0:
                boolean z = qb7Var.g0.d.r;
                ov ovVar = qb7Var.f;
                if (z) {
                    ovVar.D0(-ovVar.computeVerticalScrollOffset(), 250, qc2.V);
                    return;
                }
                ovVar.D0(ovVar.computeVerticalScrollRange() - (ovVar.computeVerticalScrollExtent() + ovVar.computeVerticalScrollOffset()), 250, qc2.V);
                return;
            default:
                qb7Var.g(true, false);
                return;
        }
    }
}
