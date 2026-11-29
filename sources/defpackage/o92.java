package defpackage;
public final class o92 implements Runnable {
    public final byte a;
    public final w92 b;

    public o92(w92 w92Var, byte b) {
        this.a = b;
        this.b = w92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        w92 w92Var = this.b;
        switch (b) {
            case 0:
                w92Var.h.requestFocus();
                return;
            case 1:
                w92Var.h.setFocusableInTouchMode(true);
                return;
            case 2:
                w92Var.finishFragment();
                return;
            case 3:
                if (w92Var.Q && !w92Var.P) {
                    w92Var.P = true;
                    op7.e().k(99, 512);
                    w92Var.c.setVisibility(0);
                    w92Var.c.setLayerType(2, null);
                    w92Var.j0(w92Var.R.e);
                    w92Var.R.a(true, true);
                    return;
                }
                return;
            case 4:
                m11.u(w92Var.getParentActivity(), "https://t.me/stickers");
                return;
            case 5:
                m11.u(w92Var.getParentActivity(), nd6.M0(2131752349, null));
                return;
            default:
                w92Var.e0(false);
                return;
        }
    }
}
