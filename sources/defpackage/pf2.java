package defpackage;
public final class pf2 implements Runnable {
    public final byte a;
    public final rf2 b;

    public pf2(rf2 rf2Var, byte b) {
        this.a = b;
        this.b = rf2Var;
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        byte b;
        byte b2 = this.a;
        rf2 rf2Var = this.b;
        switch (b2) {
            case 0:
                rf2Var.c(true);
                return;
            default:
                rf2Var.e = rf2Var.b();
                byte b3 = rf2Var.f;
                byte b4 = rf2Var.h;
                gw1 gw1Var = rf2Var.a;
                if (rf2Var.b == null) {
                    if (gw1Var.getUserConfig().e() == gw1Var.a()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = 3;
                    } else {
                        i = 0;
                    }
                    ?? ib9Var = new ib9(i, gw1Var.getCurrentAccount(), gw1Var.getResourceProvider(), rf2Var.getContext(), rf2Var.a);
                    ib9Var.n1 = 1.0f;
                    ib9Var.setWillNotDraw(false);
                    rf2Var.b = ib9Var;
                    int M = ul.M(4.0f);
                    if (fg6.a0) {
                        b = 0;
                    } else {
                        b = b4;
                    }
                    int i2 = M + b;
                    int M2 = ul.M(4.0f);
                    int M3 = ul.M(4.0f);
                    if (!fg6.a0) {
                        b4 = 0;
                    }
                    ib9Var.setPadding(i2, M2, M3 + b4, ul.M(b3));
                    rf2Var.b.setDelegate(new mhd(rf2Var));
                    rf2Var.b.setClipChildren(false);
                    rf2Var.b.setClipToPadding(false);
                    rf2Var.addView(rf2Var.b, n0f.e(-2, b3 + 70, 5));
                }
                rf2Var.c(false);
                if (rf2Var.b.isEnabled()) {
                    rf2Var.y = true;
                    rf2Var.b.m(rf2Var.e, gw1Var.s8, true);
                    rf2Var.b.p(false);
                    return;
                }
                rf2Var.y = false;
                rf2Var.b.setTransitionProgress(1.0f);
                return;
        }
    }
}
