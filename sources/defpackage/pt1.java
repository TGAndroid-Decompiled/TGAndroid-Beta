package defpackage;
public final class pt1 implements Runnable {
    public final byte a;
    public final qt1 b;

    public pt1(qt1 qt1Var, byte b) {
        this.a = b;
        this.b = qt1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qt1 qt1Var = this.b;
        switch (b) {
            case 0:
                ts1 ts1Var = qt1Var.I.a0;
                if (ts1Var != null) {
                    ts1Var.n1();
                    return;
                }
                return;
            default:
                ts1 ts1Var2 = qt1Var.I.a0;
                if (ts1Var2 != null) {
                    ts1Var2.U0 = false;
                    tz1 tz1Var = ts1Var2.V0;
                    if (tz1Var != null) {
                        tz1Var.t(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
