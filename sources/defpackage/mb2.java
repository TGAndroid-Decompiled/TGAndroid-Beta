package defpackage;
public final class mb2 implements Runnable {
    public final byte a;
    public final ub2 b;

    public mb2(ub2 ub2Var, byte b) {
        this.a = b;
        this.b = ub2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ub2 ub2Var = this.b;
        switch (b) {
            case 0:
                ub2Var.h.requestFocus();
                return;
            case 1:
                ub2Var.h.setFocusableInTouchMode(true);
                return;
            case 2:
                ub2Var.finishFragment();
                return;
            case 3:
                if (ub2Var.T && !ub2Var.S) {
                    ub2Var.S = true;
                    v18.e().k(101, 512);
                    ub2Var.c.setVisibility(0);
                    ub2Var.c.setLayerType(2, null);
                    ub2Var.q0(ub2Var.U.e);
                    ub2Var.U.a(true, true);
                    return;
                }
                return;
            case 4:
                l21.u(ub2Var.getParentActivity(), "https://t.me/stickers");
                return;
            case 5:
                l21.u(ub2Var.getParentActivity(), on6.M0(2131752375, null));
                return;
            default:
                ub2Var.l0(false);
                return;
        }
    }
}
