package defpackage;
public final class da2 implements Runnable {
    public final byte a;
    public final la2 b;

    public da2(la2 la2Var, byte b) {
        this.a = b;
        this.b = la2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        la2 la2Var = this.b;
        switch (b) {
            case 0:
                la2Var.h.requestFocus();
                return;
            case 1:
                la2Var.m0(false);
                return;
            case 2:
                la2Var.h.setFocusableInTouchMode(true);
                return;
            case 3:
                la2Var.finishFragment();
                return;
            case 4:
                if (la2Var.T && !la2Var.S) {
                    la2Var.S = true;
                    yv7.e().k(101, 512);
                    la2Var.c.setVisibility(0);
                    la2Var.c.setLayerType(2, null);
                    la2Var.r0(la2Var.U.e);
                    la2Var.U.a(true, true);
                    return;
                }
                return;
            case 5:
                e21.u(la2Var.getParentActivity(), "https://t.me/stickers");
                return;
            default:
                e21.u(la2Var.getParentActivity(), ki6.M0(2131752340, null));
                return;
        }
    }
}
