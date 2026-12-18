package defpackage;
public final class eh2 implements Runnable {
    public final byte a;
    public final gh2 b;

    public eh2(gh2 gh2Var, byte b) {
        this.a = b;
        this.b = gh2Var;
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        byte b;
        byte b2 = this.a;
        gh2 gh2Var = this.b;
        switch (b2) {
            case 0:
                gh2Var.c(true);
                return;
            default:
                gh2Var.e = gh2Var.b();
                byte b3 = gh2Var.f;
                byte b4 = gh2Var.h;
                zw1 zw1Var = gh2Var.a;
                if (gh2Var.b == null) {
                    if (zw1Var.getUserConfig().e() == zw1Var.a()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = 3;
                    } else {
                        i = 0;
                    }
                    ?? hk9Var = new hk9(i, zw1Var.getCurrentAccount(), zw1Var.getResourceProvider(), gh2Var.getContext(), gh2Var.a);
                    hk9Var.q1 = 1.0f;
                    hk9Var.setWillNotDraw(false);
                    gh2Var.b = hk9Var;
                    int M = cm.M(4.0f);
                    if (on6.a0) {
                        b = 0;
                    } else {
                        b = b4;
                    }
                    int i2 = M + b;
                    int M2 = cm.M(4.0f);
                    int M3 = cm.M(4.0f);
                    if (!on6.a0) {
                        b4 = 0;
                    }
                    hk9Var.setPadding(i2, M2, M3 + b4, cm.M(b3));
                    gh2Var.b.setDelegate(new uu6(gh2Var));
                    gh2Var.b.setClipChildren(false);
                    gh2Var.b.setClipToPadding(false);
                    gh2Var.addView(gh2Var.b, zdf.e(-2, b3 + 70, 5));
                }
                gh2Var.c(false);
                if (gh2Var.b.isEnabled()) {
                    gh2Var.y = true;
                    gh2Var.b.m(gh2Var.e, zw1Var.v8, true);
                    gh2Var.b.p(false);
                    return;
                }
                gh2Var.y = false;
                gh2Var.b.setTransitionProgress(1.0f);
                return;
        }
    }
}
