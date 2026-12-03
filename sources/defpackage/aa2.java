package defpackage;
public final class aa2 implements Runnable {
    public final byte a;
    public final ia2 b;

    public aa2(ia2 ia2Var, byte b) {
        this.a = b;
        this.b = ia2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ia2 ia2Var = this.b;
        switch (b) {
            case 0:
                ia2Var.h.requestFocus();
                return;
            case 1:
                ia2Var.h.setFocusableInTouchMode(true);
                return;
            case 2:
                ia2Var.finishFragment();
                return;
            case 3:
                if (ia2Var.Q && !ia2Var.P) {
                    ia2Var.P = true;
                    es7.e().k(99, 512);
                    ia2Var.c.setVisibility(0);
                    ia2Var.c.setLayerType(2, null);
                    ia2Var.j0(ia2Var.R.e);
                    ia2Var.R.a(true, true);
                    return;
                }
                return;
            case 4:
                l11.u(ia2Var.getParentActivity(), "https://t.me/stickers");
                return;
            case 5:
                l11.u(ia2Var.getParentActivity(), qf6.M0(2131752373, null));
                return;
            default:
                ia2Var.e0(false);
                return;
        }
    }
}
