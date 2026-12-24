package defpackage;
public final class b92 implements Runnable {
    public final byte a;
    public final l92 b;

    public b92(l92 l92Var, byte b) {
        this.a = b;
        this.b = l92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        l92 l92Var = this.b;
        switch (b) {
            case 0:
                l92 l92Var2 = this.b;
                l92Var2.W(true, 2147483646, 0, 0L, false);
                fe7 fe7Var = l92Var2.l0;
                if (fe7Var != null) {
                    fe7Var.f(false);
                    l92Var2.l0 = null;
                    return;
                }
                return;
            case 1:
                l92 l92Var3 = this.b;
                l92Var3.W(false, 0, 0, 0L, false);
                fe7 fe7Var2 = l92Var3.l0;
                if (fe7Var2 != null) {
                    fe7Var2.f(true);
                    l92Var3.l0 = null;
                    return;
                }
                return;
            case 2:
                if (!znc.h(l92Var.J).p()) {
                    new lv8(l92Var.d.k1, l92Var.getContext(), l92Var.J, 43, true).show();
                    return;
                }
                return;
            case 3:
                if (l92Var.a0 && l92Var.c0 == null && l92Var.d0 == 0) {
                    l92Var.q0();
                    return;
                }
                return;
            case 4:
                mt9 mt9Var = l92Var.L;
                if (mt9Var != null) {
                    mt9Var.setSendEnabled(l92Var.K.Q3());
                    return;
                }
                return;
            default:
                l92Var.y0();
                return;
        }
    }
}
