package defpackage;
public final class kf2 implements Runnable {
    public final byte a;
    public final mf2 b;

    public kf2(mf2 mf2Var, byte b) {
        this.a = b;
        this.b = mf2Var;
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        byte b;
        byte b2 = this.a;
        mf2 mf2Var = this.b;
        switch (b2) {
            case 0:
                mf2Var.c(true);
                return;
            default:
                mf2Var.e = mf2Var.b();
                byte b3 = mf2Var.f;
                byte b4 = mf2Var.h;
                bw1 bw1Var = mf2Var.a;
                if (mf2Var.b == null) {
                    if (bw1Var.getUserConfig().e() == bw1Var.a()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = 3;
                    } else {
                        i = 0;
                    }
                    ?? za9Var = new za9(i, bw1Var.getCurrentAccount(), bw1Var.getResourceProvider(), mf2Var.getContext(), mf2Var.a);
                    za9Var.n1 = 1.0f;
                    za9Var.setWillNotDraw(false);
                    mf2Var.b = za9Var;
                    int M = pl.M(4.0f);
                    if (ag6.a0) {
                        b = 0;
                    } else {
                        b = b4;
                    }
                    int i2 = M + b;
                    int M2 = pl.M(4.0f);
                    int M3 = pl.M(4.0f);
                    if (!ag6.a0) {
                        b4 = 0;
                    }
                    za9Var.setPadding(i2, M2, M3 + b4, pl.M(b3));
                    mf2Var.b.setDelegate(new qt9(mf2Var, (byte) 21));
                    mf2Var.b.setClipChildren(false);
                    mf2Var.b.setClipToPadding(false);
                    mf2Var.addView(mf2Var.b, j0f.e(-2, b3 + 70, 5));
                }
                mf2Var.c(false);
                if (mf2Var.b.isEnabled()) {
                    mf2Var.y = true;
                    mf2Var.b.m(mf2Var.e, bw1Var.s8, true);
                    mf2Var.b.p(false);
                    return;
                }
                mf2Var.y = false;
                mf2Var.b.setTransitionProgress(1.0f);
                return;
        }
    }
}
