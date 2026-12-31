package defpackage;
public final class ge2 implements Runnable {
    public final byte a;
    public final ie2 b;

    public ge2(ie2 ie2Var, byte b) {
        this.a = b;
        this.b = ie2Var;
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        byte b;
        byte b2 = this.a;
        ie2 ie2Var = this.b;
        switch (b2) {
            case 0:
                ie2Var.c(true);
                return;
            default:
                ie2Var.e = ie2Var.b();
                byte b3 = ie2Var.f;
                byte b4 = ie2Var.h;
                wu1 wu1Var = ie2Var.a;
                if (ie2Var.b == null) {
                    if (wu1Var.getUserConfig().e() == wu1Var.a()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = 3;
                    } else {
                        i = 0;
                    }
                    ?? c99Var = new c99(i, wu1Var.getCurrentAccount(), wu1Var.getResourceProvider(), ie2Var.getContext(), ie2Var.a);
                    c99Var.q1 = 1.0f;
                    c99Var.setWillNotDraw(false);
                    ie2Var.b = c99Var;
                    int M = pm.M(4.0f);
                    if (rf6.a0) {
                        b = 0;
                    } else {
                        b = b4;
                    }
                    int i2 = M + b;
                    int M2 = pm.M(4.0f);
                    int M3 = pm.M(4.0f);
                    if (!rf6.a0) {
                        b4 = 0;
                    }
                    c99Var.setPadding(i2, M2, M3 + b4, pm.M(b3));
                    ie2Var.b.setDelegate(new dig(ie2Var));
                    ie2Var.b.setClipChildren(false);
                    ie2Var.b.setClipToPadding(false);
                    ie2Var.addView(ie2Var.b, g2i.e(-2, b3 + 70, 5));
                }
                ie2Var.c(false);
                if (ie2Var.b.isEnabled()) {
                    ie2Var.y = true;
                    ie2Var.b.m(ie2Var.e, wu1Var.y8, true);
                    ie2Var.b.p(false);
                    return;
                }
                ie2Var.y = false;
                ie2Var.b.setTransitionProgress(1.0f);
                return;
        }
    }
}
