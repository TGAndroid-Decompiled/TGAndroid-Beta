package defpackage;
public final class g92 implements Runnable {
    public final byte a;
    public final q92 b;

    public g92(q92 q92Var, byte b) {
        this.a = b;
        this.b = q92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        q92 q92Var = this.b;
        switch (b) {
            case 0:
                q92 q92Var2 = this.b;
                q92Var2.X(true, 2147483646, 0, 0L, false);
                ed7 ed7Var = q92Var2.l0;
                if (ed7Var != null) {
                    ed7Var.f(false);
                    q92Var2.l0 = null;
                    return;
                }
                return;
            case 1:
                q92 q92Var3 = this.b;
                q92Var3.X(false, 0, 0, 0L, false);
                ed7 ed7Var2 = q92Var3.l0;
                if (ed7Var2 != null) {
                    ed7Var2.f(true);
                    q92Var3.l0 = null;
                    return;
                }
                return;
            case 2:
                if (!ilc.h(q92Var.J).p()) {
                    new ut8(q92Var.d.k1, q92Var.getContext(), q92Var.J, 43, true).show();
                    return;
                }
                return;
            case 3:
                if (q92Var.a0 && q92Var.c0 == null && q92Var.d0 == 0) {
                    q92Var.q0();
                    return;
                }
                return;
            case 4:
                rr9 rr9Var = q92Var.L;
                if (rr9Var != null) {
                    rr9Var.setSendEnabled(q92Var.K.P3());
                    return;
                }
                return;
            default:
                q92Var.y0();
                return;
        }
    }
}
