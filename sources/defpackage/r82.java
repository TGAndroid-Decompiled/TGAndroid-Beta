package defpackage;
public final class r82 implements Runnable {
    public final byte a;
    public final z82 b;

    public r82(z82 z82Var, byte b) {
        this.a = b;
        this.b = z82Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        z82 z82Var = this.b;
        switch (b) {
            case 0:
                z82Var.h.requestFocus();
                return;
            case 1:
                z82Var.h.setFocusableInTouchMode(true);
                return;
            case 2:
                z82Var.finishFragment();
                return;
            case 3:
                if (z82Var.Q && !z82Var.P) {
                    z82Var.P = true;
                    ep7.e().k(99, 512);
                    z82Var.c.setVisibility(0);
                    z82Var.c.setLayerType(2, null);
                    z82Var.h0(z82Var.R.e);
                    z82Var.R.a(true, true);
                    return;
                }
                return;
            case 4:
                n01.u(z82Var.getParentActivity(), "https://t.me/stickers");
                return;
            case 5:
                n01.u(z82Var.getParentActivity(), sc6.M0(2131752373, null));
                return;
            default:
                z82Var.c0(false);
                return;
        }
    }
}
