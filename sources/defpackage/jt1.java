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
                ps1 ps1Var = kt1Var.I.b0;
                if (ps1Var != null) {
                    ps1Var.U0 = false;
                    mz1 mz1Var = ps1Var.V0;
                    if (mz1Var != null) {
                        mz1Var.s(false);
                        return;
                    }
                    return;
                }
                return;
            default:
                ps1 ps1Var2 = kt1Var.I.b0;
                if (ps1Var2 != null) {
                    ps1Var2.o1();
                    return;
                }
                return;
        }
    }
}
