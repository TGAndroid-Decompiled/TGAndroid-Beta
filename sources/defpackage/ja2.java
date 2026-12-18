package defpackage;
public final class ja2 implements Runnable {
    public final byte a;
    public final ta2 b;

    public ja2(ta2 ta2Var, byte b) {
        this.a = b;
        this.b = ta2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ta2 ta2Var = this.b;
        switch (b) {
            case 0:
                ta2 ta2Var2 = this.b;
                ta2Var2.W(true, 2147483646, 0, 0L, false);
                ui7 ui7Var = ta2Var2.o0;
                if (ui7Var != null) {
                    ui7Var.f(false);
                    ta2Var2.o0 = null;
                    return;
                }
                return;
            case 1:
                ta2 ta2Var3 = this.b;
                ta2Var3.W(false, 0, 0, 0L, false);
                ui7 ui7Var2 = ta2Var3.o0;
                if (ui7Var2 != null) {
                    ui7Var2.f(true);
                    ta2Var3.o0 = null;
                    return;
                }
                return;
            case 2:
                if (!ztc.h(ta2Var.M).p()) {
                    new m09(ta2Var.d.n1, ta2Var.getContext(), ta2Var.M, 43, true).show();
                    return;
                }
                return;
            case 3:
                if (ta2Var.d0 && ta2Var.f0 == null && ta2Var.g0 == 0) {
                    ta2Var.p0();
                    return;
                }
                return;
            case 4:
                py9 py9Var = ta2Var.O;
                if (py9Var != null) {
                    py9Var.setSendEnabled(ta2Var.N.P3());
                    return;
                }
                return;
            default:
                ta2Var.x0();
                return;
        }
    }
}
