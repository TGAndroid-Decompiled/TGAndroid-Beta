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
                ma2Var.h.setFocusableInTouchMode(true);
                return;
            case 2:
                ma2Var.finishFragment();
                return;
            case 3:
                if (ma2Var.Q && !ma2Var.P) {
                    ma2Var.P = true;
                    yt7.e().k(101, 512);
                    ma2Var.c.setVisibility(0);
                    ma2Var.c.setLayerType(2, null);
                    ma2Var.j0(ma2Var.R.e);
                    ma2Var.R.a(true, true);
                    return;
                }
                return;
            case 4:
                q11.u(ma2Var.getParentActivity(), "https://t.me/stickers");
                return;
            case 5:
                q11.u(ma2Var.getParentActivity(), fg6.M0(2131752374, null));
                return;
            default:
                ma2Var.e0(false);
                return;
        }
    }
}
