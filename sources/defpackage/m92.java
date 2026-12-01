package defpackage;
public final class m92 implements Runnable {
    public final byte a;
    public final u92 b;

    public m92(u92 u92Var, byte b) {
        this.a = b;
        this.b = u92Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        u92 u92Var = this.b;
        switch (b) {
            case 0:
                u92Var.h.requestFocus();
                return;
            case 1:
                u92Var.h.setFocusableInTouchMode(true);
                return;
            case 2:
                u92Var.finishFragment();
                return;
            case 3:
                if (u92Var.Q && !u92Var.P) {
                    u92Var.P = true;
                    or7.e().k(99, 512);
                    u92Var.c.setVisibility(0);
                    u92Var.c.setLayerType(2, null);
                    u92Var.j0(u92Var.R.e);
                    u92Var.R.a(true, true);
                    return;
                }
                return;
            case 4:
                y01.u(u92Var.getParentActivity(), "https://t.me/stickers");
                return;
            case 5:
                y01.u(u92Var.getParentActivity(), ue6.M0(2131752373, null));
                return;
            default:
                u92Var.e0(false);
                return;
        }
    }
}
