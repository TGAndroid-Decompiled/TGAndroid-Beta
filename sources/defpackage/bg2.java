package defpackage;
public final class bg2 implements Runnable {
    public final byte a;
    public final dg2 b;

    public bg2(dg2 dg2Var, byte b) {
        this.a = b;
        this.b = dg2Var;
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        byte b;
        byte b2 = this.a;
        dg2 dg2Var = this.b;
        switch (b2) {
            case 0:
                dg2Var.c(true);
                return;
            default:
                dg2Var.e = dg2Var.b();
                byte b3 = dg2Var.f;
                byte b4 = dg2Var.h;
                zv1 zv1Var = dg2Var.a;
                if (dg2Var.b == null) {
                    if (zv1Var.getUserConfig().e() == zv1Var.a()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = 3;
                    } else {
                        i = 0;
                    }
                    ?? hf9Var = new hf9(i, zv1Var.getCurrentAccount(), zv1Var.getResourceProvider(), dg2Var.getContext(), dg2Var.a);
                    hf9Var.n1 = 1.0f;
                    hf9Var.setWillNotDraw(false);
                    dg2Var.b = hf9Var;
                    int M = bm.M(4.0f);
                    if (wi6.a0) {
                        b = 0;
                    } else {
                        b = b4;
                    }
                    int i2 = M + b;
                    int M2 = bm.M(4.0f);
                    int M3 = bm.M(4.0f);
                    if (!wi6.a0) {
                        b4 = 0;
                    }
                    hf9Var.setPadding(i2, M2, M3 + b4, bm.M(b3));
                    dg2Var.b.setDelegate(new cq6(dg2Var, (byte) 17));
                    dg2Var.b.setClipChildren(false);
                    dg2Var.b.setClipToPadding(false);
                    dg2Var.addView(dg2Var.b, n6f.e(-2, b3 + 70, 5));
                }
                dg2Var.c(false);
                if (dg2Var.b.isEnabled()) {
                    dg2Var.y = true;
                    dg2Var.b.m(dg2Var.e, zv1Var.u8, true);
                    dg2Var.b.p(false);
                    return;
                }
                dg2Var.y = false;
                dg2Var.b.setTransitionProgress(1.0f);
                return;
        }
    }
}
