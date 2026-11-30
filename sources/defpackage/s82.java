package defpackage;
public final class s82 implements Runnable {
    public final byte a;
    public final a92 b;

    public s82(a92 a92Var, byte b) {
        this.a = b;
        this.b = a92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        a92 a92Var = this.b;
        switch (b) {
            case 0:
                a92Var.h.requestFocus();
                return;
            case 1:
                a92Var.h.setFocusableInTouchMode(true);
                return;
            case 2:
                a92Var.finishFragment();
                return;
            case 3:
                if (a92Var.Q && !a92Var.P) {
                    a92Var.P = true;
                    lq7.e().k(99, 512);
                    a92Var.c.setVisibility(0);
                    a92Var.c.setLayerType(2, null);
                    a92Var.i0(a92Var.R.e);
                    a92Var.R.a(true, true);
                    return;
                }
                return;
            case 4:
                n01.u(a92Var.getParentActivity(), "https://t.me/stickers");
                return;
            case 5:
                n01.u(a92Var.getParentActivity(), xd6.M0(2131752373, null));
                return;
            default:
                a92Var.d0(false);
                return;
        }
    }
}
