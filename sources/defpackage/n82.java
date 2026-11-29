package defpackage;
public final class n82 implements Runnable {
    public final byte a;
    public final y82 b;

    public n82(y82 y82Var, byte b) {
        this.a = b;
        this.b = y82Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        y82 y82Var = this.b;
        switch (b) {
            case 0:
                y82 y82Var2 = this.b;
                y82Var2.K(true, 2147483646, 0, 0L, false);
                r87 r87Var = y82Var2.P;
                if (r87Var != null) {
                    r87Var.f(false);
                    y82Var2.P = null;
                    return;
                }
                return;
            case 1:
                y82 y82Var3 = this.b;
                y82Var3.K(false, 0, 0, 0L, false);
                r87 r87Var2 = y82Var3.P;
                if (r87Var2 != null) {
                    r87Var2.f(true);
                    y82Var3.P = null;
                    return;
                }
                return;
            case 2:
                if (!aec.h(y82Var.n).p()) {
                    new jn8(y82Var.b.Z1, y82Var.getContext(), y82Var.n, 43, true).show();
                    return;
                }
                return;
            case 3:
                ml9 ml9Var = y82Var.s;
                if (ml9Var != null) {
                    ml9Var.setSendEnabled(y82Var.r.K3());
                    return;
                }
                return;
            default:
                y82Var.f0();
                return;
        }
    }
}
