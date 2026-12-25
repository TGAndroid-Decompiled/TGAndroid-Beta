package defpackage;
public final class lc2 implements Runnable {
    public final byte a;
    public final tc2 b;

    public lc2(tc2 tc2Var, byte b) {
        this.a = b;
        this.b = tc2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        tc2 tc2Var = this.b;
        switch (b) {
            case 0:
                tc2Var.h.requestFocus();
                return;
            case 1:
                tc2Var.h.setFocusableInTouchMode(true);
                return;
            case 2:
                tc2Var.finishFragment();
                return;
            case 3:
                if (tc2Var.T && !tc2Var.S) {
                    tc2Var.S = true;
                    v28.e().k(101, 512);
                    tc2Var.c.setVisibility(0);
                    tc2Var.c.setLayerType(2, null);
                    tc2Var.q0(tc2Var.U.e);
                    tc2Var.U.a(true, true);
                    return;
                }
                return;
            case 4:
                k31.u(tc2Var.getParentActivity(), "https://t.me/stickers");
                return;
            case 5:
                k31.u(tc2Var.getParentActivity(), uo6.M0(2131752340, null));
                return;
            default:
                tc2Var.l0(false);
                return;
        }
    }
}
