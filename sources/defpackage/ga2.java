package defpackage;
public final class ga2 implements Runnable {
    public final byte a;
    public final oa2 b;

    public ga2(oa2 oa2Var, byte b) {
        this.a = b;
        this.b = oa2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        oa2 oa2Var = this.b;
        switch (b) {
            case 0:
                oa2Var.h.requestFocus();
                return;
            case 1:
                oa2Var.h.setFocusableInTouchMode(true);
                return;
            case 2:
                oa2Var.finishFragment();
                return;
            case 3:
                if (oa2Var.Q && !oa2Var.P) {
                    oa2Var.P = true;
                    ru7.e().k(101, 512);
                    oa2Var.c.setVisibility(0);
                    oa2Var.c.setLayerType(2, null);
                    oa2Var.k0(oa2Var.R.e);
                    oa2Var.R.a(true, true);
                    return;
                }
                return;
            case 4:
                v11.u(oa2Var.getParentActivity(), "https://t.me/stickers");
                return;
            case 5:
                v11.u(oa2Var.getParentActivity(), jh6.M0(2131752375, null));
                return;
            default:
                oa2Var.f0(false);
                return;
        }
    }
}
