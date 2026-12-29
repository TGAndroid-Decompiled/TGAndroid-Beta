package defpackage;
public final class nt1 implements Runnable {
    public final byte a;
    public final ot1 b;

    public nt1(ot1 ot1Var, byte b) {
        this.a = b;
        this.b = ot1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ot1 ot1Var = this.b;
        switch (b) {
            case 0:
                ts1 ts1Var = ot1Var.L.e0;
                if (ts1Var != null) {
                    ts1Var.X0 = false;
                    pz1 pz1Var = ts1Var.Y0;
                    if (pz1Var != null) {
                        pz1Var.s(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                ts1 ts1Var2 = ot1Var.L.e0;
                if (ts1Var2 != null) {
                    ts1Var2.u1();
                    return;
                }
                return;
        }
    }
}
