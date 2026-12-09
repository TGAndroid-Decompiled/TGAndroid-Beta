package defpackage;
public final class tf2 implements Runnable {
    public final byte a;
    public final vf2 b;

    public tf2(vf2 vf2Var, byte b) {
        this.a = b;
        this.b = vf2Var;
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        byte b;
        byte b2 = this.a;
        vf2 vf2Var = this.b;
        switch (b2) {
            case 0:
                vf2Var.c(true);
                return;
            default:
                vf2Var.e = vf2Var.b();
                byte b3 = vf2Var.f;
                byte b4 = vf2Var.h;
                kw1 kw1Var = vf2Var.a;
                if (vf2Var.b == null) {
                    if (kw1Var.getUserConfig().e() == kw1Var.a()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = 3;
                    } else {
                        i = 0;
                    }
                    ?? nc9Var = new nc9(i, kw1Var.getCurrentAccount(), kw1Var.getResourceProvider(), vf2Var.getContext(), vf2Var.a);
                    nc9Var.n1 = 1.0f;
                    nc9Var.setWillNotDraw(false);
                    vf2Var.b = nc9Var;
                    int M = bm.M(4.0f);
                    if (kh6.a0) {
                        b = 0;
                    } else {
                        b = b4;
                    }
                    int i2 = M + b;
                    int M2 = bm.M(4.0f);
                    int M3 = bm.M(4.0f);
                    if (!kh6.a0) {
                        b4 = 0;
                    }
                    nc9Var.setPadding(i2, M2, M3 + b4, bm.M(b3));
                    vf2Var.b.setDelegate(new fid(vf2Var, (byte) 22));
                    vf2Var.b.setClipChildren(false);
                    vf2Var.b.setClipToPadding(false);
                    vf2Var.addView(vf2Var.b, k1f.e(-2, b3 + 70, 5));
                }
                vf2Var.c(false);
                if (vf2Var.b.isEnabled()) {
                    vf2Var.y = true;
                    vf2Var.b.m(vf2Var.e, kw1Var.s8, true);
                    vf2Var.b.p(false);
                    return;
                }
                vf2Var.y = false;
                vf2Var.b.setTransitionProgress(1.0f);
                return;
        }
    }
}
