package defpackage;
public final class fc2 implements Runnable {
    public final byte a;
    public final nc2 b;

    public fc2(nc2 nc2Var, byte b) {
        this.a = b;
        this.b = nc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        nc2 nc2Var = this.b;
        switch (b) {
            case 0:
                nc2Var.h.requestFocus();
                return;
            case 1:
                nc2Var.h.setFocusableInTouchMode(true);
                return;
            case 2:
                nc2Var.finishFragment();
                return;
            case 3:
                if (nc2Var.T && !nc2Var.S) {
                    nc2Var.S = true;
                    e38.e().k(101, 512);
                    nc2Var.c.setVisibility(0);
                    nc2Var.c.setLayerType(2, null);
                    nc2Var.r0(nc2Var.U.e);
                    nc2Var.U.a(true, true);
                    return;
                }
                return;
            case 4:
                g31.u(nc2Var.getParentActivity(), "https://t.me/stickers");
                return;
            case 5:
                g31.u(nc2Var.getParentActivity(), qo6.M0(2131752340, null));
                return;
            default:
                nc2Var.m0(false);
                return;
        }
    }
}
