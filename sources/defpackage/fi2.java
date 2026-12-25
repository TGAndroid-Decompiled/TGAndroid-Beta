package defpackage;
public final class fi2 implements Runnable {
    public final byte a;
    public final hi2 b;

    public fi2(hi2 hi2Var, byte b) {
        this.a = b;
        this.b = hi2Var;
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        byte b;
        byte b2 = this.a;
        hi2 hi2Var = this.b;
        switch (b2) {
            case 0:
                hi2Var.c(true);
                return;
            default:
                hi2Var.e = hi2Var.b();
                byte b3 = hi2Var.f;
                byte b4 = hi2Var.h;
                wx1 wx1Var = hi2Var.a;
                if (hi2Var.b == null) {
                    if (wx1Var.getUserConfig().e() == wx1Var.a()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = 3;
                    } else {
                        i = 0;
                    }
                    ?? bl9Var = new bl9(i, wx1Var.getCurrentAccount(), wx1Var.getResourceProvider(), hi2Var.getContext(), hi2Var.a);
                    bl9Var.q1 = 1.0f;
                    bl9Var.setWillNotDraw(false);
                    hi2Var.b = bl9Var;
                    int M = cn.M(4.0f);
                    if (uo6.a0) {
                        b = 0;
                    } else {
                        b = b4;
                    }
                    int i2 = M + b;
                    int M2 = cn.M(4.0f);
                    int M3 = cn.M(4.0f);
                    if (!uo6.a0) {
                        b4 = 0;
                    }
                    bl9Var.setPadding(i2, M2, M3 + b4, cn.M(b3));
                    hi2Var.b.setDelegate(new bw6(hi2Var));
                    hi2Var.b.setClipChildren(false);
                    hi2Var.b.setClipToPadding(false);
                    hi2Var.addView(hi2Var.b, eff.e(-2, b3 + 70, 5));
                }
                hi2Var.c(false);
                if (hi2Var.b.isEnabled()) {
                    hi2Var.y = true;
                    hi2Var.b.m(hi2Var.e, wx1Var.x8, true);
                    hi2Var.b.p(false);
                    return;
                }
                hi2Var.y = false;
                hi2Var.b.setTransitionProgress(1.0f);
                return;
        }
    }
}
