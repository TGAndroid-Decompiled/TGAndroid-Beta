package defpackage;
public final class gb2 implements Runnable {
    public final byte a;
    public final qb2 b;

    public gb2(qb2 qb2Var, byte b) {
        this.a = b;
        this.b = qb2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qb2 qb2Var = this.b;
        switch (b) {
            case 0:
                qb2 qb2Var2 = this.b;
                qb2Var2.W(true, 2147483646, 0, 0L, false);
                fk7 fk7Var = qb2Var2.o0;
                if (fk7Var != null) {
                    fk7Var.f(false);
                    qb2Var2.o0 = null;
                    return;
                }
                return;
            case 1:
                qb2 qb2Var3 = this.b;
                qb2Var3.W(false, 0, 0, 0L, false);
                fk7 fk7Var2 = qb2Var3.o0;
                if (fk7Var2 != null) {
                    fk7Var2.f(true);
                    qb2Var3.o0 = null;
                    return;
                }
                return;
            case 2:
                if (!hwc.h(qb2Var.M).p()) {
                    new z19(qb2Var.d.n1, qb2Var.getContext(), qb2Var.M, 43, true).show();
                    return;
                }
                return;
            case 3:
                if (qb2Var.d0 && qb2Var.f0 == null && qb2Var.g0 == 0) {
                    qb2Var.p0();
                    return;
                }
                return;
            case 4:
                g0a g0aVar = qb2Var.O;
                if (g0aVar != null) {
                    g0aVar.setSendEnabled(qb2Var.N.Q3());
                    return;
                }
                return;
            default:
                qb2Var.y0();
                return;
        }
    }
}
