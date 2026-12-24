package defpackage;
public final class hi2 implements Runnable {
    public final byte a;
    public final ji2 b;

    public hi2(ji2 ji2Var, byte b) {
        this.a = b;
        this.b = ji2Var;
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        byte b;
        byte b2 = this.a;
        ji2 ji2Var = this.b;
        switch (b2) {
            case 0:
                ji2Var.c(true);
                return;
            default:
                ji2Var.e = ji2Var.b();
                byte b3 = ji2Var.f;
                byte b4 = ji2Var.h;
                yx1 yx1Var = ji2Var.a;
                if (ji2Var.b == null) {
                    if (yx1Var.getUserConfig().e() == yx1Var.a()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = 3;
                    } else {
                        i = 0;
                    }
                    ?? bm9Var = new bm9(i, yx1Var.getCurrentAccount(), yx1Var.getResourceProvider(), ji2Var.getContext(), ji2Var.a);
                    bm9Var.q1 = 1.0f;
                    bm9Var.setWillNotDraw(false);
                    ji2Var.b = bm9Var;
                    int M = cn.M(4.0f);
                    if (xo6.a0) {
                        b = 0;
                    } else {
                        b = b4;
                    }
                    int i2 = M + b;
                    int M2 = cn.M(4.0f);
                    int M3 = cn.M(4.0f);
                    if (!xo6.a0) {
                        b4 = 0;
                    }
                    bm9Var.setPadding(i2, M2, M3 + b4, cn.M(b3));
                    ji2Var.b.setDelegate(new ew6(ji2Var));
                    ji2Var.b.setClipChildren(false);
                    ji2Var.b.setClipToPadding(false);
                    ji2Var.addView(ji2Var.b, mgf.e(-2, b3 + 70, 5));
                }
                ji2Var.c(false);
                if (ji2Var.b.isEnabled()) {
                    ji2Var.y = true;
                    ji2Var.b.m(ji2Var.e, yx1Var.x8, true);
                    ji2Var.b.p(false);
                    return;
                }
                ji2Var.y = false;
                ji2Var.b.setTransitionProgress(1.0f);
                return;
        }
    }
}
