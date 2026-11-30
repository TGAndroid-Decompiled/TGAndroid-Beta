package defpackage;
public final class r72 implements Runnable {
    public final byte a;
    public final c82 b;

    public r72(c82 c82Var, byte b) {
        this.a = b;
        this.b = c82Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        c82 c82Var = this.b;
        switch (b) {
            case 0:
                c82 c82Var2 = this.b;
                c82Var2.L(true, 2147483646, 0, 0L, false);
                z87 z87Var = c82Var2.P;
                if (z87Var != null) {
                    z87Var.f(false);
                    c82Var2.P = null;
                    return;
                }
                return;
            case 1:
                c82 c82Var3 = this.b;
                c82Var3.L(false, 0, 0, 0L, false);
                z87 z87Var2 = c82Var3.P;
                if (z87Var2 != null) {
                    z87Var2.f(true);
                    c82Var3.P = null;
                    return;
                }
                return;
            case 2:
                if (!wec.h(c82Var.n).p()) {
                    new io8(c82Var.b.Z1, c82Var.getContext(), c82Var.n, 43, true).show();
                    return;
                }
                return;
            case 3:
                jm9 jm9Var = c82Var.s;
                if (jm9Var != null) {
                    jm9Var.setSendEnabled(c82Var.r.L3());
                    return;
                }
                return;
            default:
                c82Var.f0();
                return;
        }
    }
}
