package defpackage;
public final class lt1 implements Runnable {
    public final byte a;
    public final mt1 b;

    public lt1(mt1 mt1Var, byte b) {
        this.a = b;
        this.b = mt1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        mt1 mt1Var = this.b;
        switch (b) {
            case 0:
                os1 os1Var = mt1Var.I.a0;
                if (os1Var != null) {
                    os1Var.n1();
                    return;
                }
                return;
            default:
                os1 os1Var2 = mt1Var.I.a0;
                if (os1Var2 != null) {
                    os1Var2.U0 = false;
                    pz1 pz1Var = os1Var2.V0;
                    if (pz1Var != null) {
                        pz1Var.s(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
