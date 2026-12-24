package defpackage;
public final class nc2 implements Runnable {
    public final byte a;
    public final vc2 b;

    public nc2(vc2 vc2Var, byte b) {
        this.a = b;
        this.b = vc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        vc2 vc2Var = this.b;
        switch (b) {
            case 0:
                vc2Var.h.requestFocus();
                return;
            case 1:
                vc2Var.h.setFocusableInTouchMode(true);
                return;
            case 2:
                vc2Var.finishFragment();
                return;
            case 3:
                if (vc2Var.T && !vc2Var.S) {
                    vc2Var.S = true;
                    j38.e().k(101, 512);
                    vc2Var.c.setVisibility(0);
                    vc2Var.c.setLayerType(2, null);
                    vc2Var.q0(vc2Var.U.e);
                    vc2Var.U.a(true, true);
                    return;
                }
                return;
            case 4:
                m31.u(vc2Var.getParentActivity(), "https://t.me/stickers");
                return;
            case 5:
                m31.u(vc2Var.getParentActivity(), xo6.M0(2131752340, null));
                return;
            default:
                vc2Var.l0(false);
                return;
        }
    }
}
