package defpackage;
public final class ja2 implements Runnable {
    public final byte a;
    public final ra2 b;

    public ja2(ra2 ra2Var, byte b) {
        this.a = b;
        this.b = ra2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        ra2 ra2Var = this.b;
        switch (b) {
            case 0:
                ra2Var.h.requestFocus();
                return;
            case 1:
                ra2Var.h.setFocusableInTouchMode(true);
                return;
            case 2:
                ra2Var.finishFragment();
                return;
            case 3:
                if (ra2Var.Q && !ra2Var.P) {
                    ra2Var.P = true;
                    sv7.e().k(101, 512);
                    ra2Var.c.setVisibility(0);
                    ra2Var.c.setLayerType(2, null);
                    ra2Var.k0(ra2Var.R.e);
                    ra2Var.R.a(true, true);
                    return;
                }
                return;
            case 4:
                v11.u(ra2Var.getParentActivity(), "https://t.me/stickers");
                return;
            case 5:
                v11.u(ra2Var.getParentActivity(), ii6.M0(2131752375, null));
                return;
            default:
                ra2Var.f0(false);
                return;
        }
    }
}
