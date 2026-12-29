package defpackage;
public final class ea2 implements Runnable {
    public final byte a;
    public final ma2 b;

    public ea2(ma2 ma2Var, byte b) {
        this.a = b;
        this.b = ma2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ma2 ma2Var = this.b;
        switch (b) {
            case 0:
                ma2Var.h.requestFocus();
                return;
            case 1:
                ma2Var.m0(false);
                return;
            case 2:
                ma2Var.h.setFocusableInTouchMode(true);
                return;
            case 3:
                ma2Var.finishFragment();
                return;
            case 4:
                if (ma2Var.T && !ma2Var.S) {
                    ma2Var.S = true;
                    ex7.e().k(101, 512);
                    ma2Var.c.setVisibility(0);
                    ma2Var.c.setLayerType(2, null);
                    ma2Var.r0(ma2Var.U.e);
                    ma2Var.U.a(true, true);
                    return;
                }
                return;
            case 5:
                f21.u(ma2Var.getParentActivity(), "https://t.me/stickers");
                return;
            default:
                f21.u(ma2Var.getParentActivity(), fj6.M0(2131752340, null));
                return;
        }
    }
}
