package defpackage;
public final class jt1 implements Runnable {
    public final byte a;
    public final kt1 b;

    public jt1(kt1 kt1Var, byte b) {
        this.a = b;
        this.b = kt1Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        kt1 kt1Var = this.b;
        switch (b) {
            case 0:
                ns1 ns1Var = kt1Var.I.a0;
                if (ns1Var != null) {
                    ns1Var.q1();
                    return;
                }
                return;
            default:
                ns1 ns1Var2 = kt1Var.I.a0;
                if (ns1Var2 != null) {
                    ns1Var2.U0 = false;
                    mz1 mz1Var = ns1Var2.V0;
                    if (mz1Var != null) {
                        mz1Var.s(false);
                        return;
                    }
                    return;
                }
                return;
        }
    }
}
