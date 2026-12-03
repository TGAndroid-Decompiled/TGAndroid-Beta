package defpackage;
public final class a92 implements Runnable {
    public final byte a;
    public final k92 b;

    public a92(k92 k92Var, byte b) {
        this.a = b;
        this.b = k92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        k92 k92Var = this.b;
        switch (b) {
            case 0:
                k92 k92Var2 = this.b;
                k92Var2.W(true, 2147483646, 0, 0L, false);
                ua7 ua7Var = k92Var2.l0;
                if (ua7Var != null) {
                    ua7Var.f(false);
                    k92Var2.l0 = null;
                    return;
                }
                return;
            case 1:
                k92 k92Var3 = this.b;
                k92Var3.W(false, 0, 0, 0L, false);
                ua7 ua7Var2 = k92Var3.l0;
                if (ua7Var2 != null) {
                    ua7Var2.f(true);
                    k92Var3.l0 = null;
                    return;
                }
                return;
            case 2:
                if (!ygc.h(k92Var.J).p()) {
                    new dq8(k92Var.d.k1, k92Var.getContext(), k92Var.J, 43, true).show();
                    return;
                }
                return;
            case 3:
                if (k92Var.a0 && k92Var.c0 == null && k92Var.d0 == 0) {
                    k92Var.p0();
                    return;
                }
                return;
            case 4:
                co9 co9Var = k92Var.L;
                if (co9Var != null) {
                    co9Var.setSendEnabled(k92Var.K.P3());
                    return;
                }
                return;
            default:
                k92Var.x0();
                return;
        }
    }
}
