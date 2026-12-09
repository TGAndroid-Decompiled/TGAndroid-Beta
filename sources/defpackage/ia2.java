package defpackage;
public final class ia2 implements Runnable {
    public final byte a;
    public final qa2 b;

    public ia2(qa2 qa2Var, byte b) {
        this.a = b;
        this.b = qa2Var;
    }

    @Override
    public final void run() {
        byte b = this.a;
        qa2 qa2Var = this.b;
        switch (b) {
            case 0:
                qa2Var.h.requestFocus();
                return;
            case 1:
                qa2Var.h.setFocusableInTouchMode(true);
                return;
            case 2:
                qa2Var.finishFragment();
                return;
            case 3:
                if (qa2Var.Q && !qa2Var.P) {
                    qa2Var.P = true;
                    dv7.e().k(101, 512);
                    qa2Var.c.setVisibility(0);
                    qa2Var.c.setLayerType(2, null);
                    qa2Var.j0(qa2Var.R.e);
                    qa2Var.R.a(true, true);
                    return;
                }
                return;
            case 4:
                v11.u(qa2Var.getParentActivity(), "https://t.me/stickers");
                return;
            case 5:
                v11.u(qa2Var.getParentActivity(), kh6.M0(2131752374, null));
                return;
            default:
                qa2Var.e0(false);
                return;
        }
    }
}
