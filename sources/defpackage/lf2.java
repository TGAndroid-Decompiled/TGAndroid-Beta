package defpackage;
public final class lf2 implements Runnable {
    public final byte a;
    public final nf2 b;

    public lf2(nf2 nf2Var, byte b) {
        this.a = b;
        this.b = nf2Var;
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        byte b;
        byte b2 = this.a;
        nf2 nf2Var = this.b;
        switch (b2) {
            case 0:
                nf2Var.c(true);
                return;
            default:
                nf2Var.e = nf2Var.b();
                byte b3 = nf2Var.f;
                byte b4 = nf2Var.h;
                cw1 cw1Var = nf2Var.a;
                if (nf2Var.b == null) {
                    if (cw1Var.getUserConfig().e() == cw1Var.a()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = 3;
                    } else {
                        i = 0;
                    }
                    ?? s99Var = new s99(i, cw1Var.getCurrentAccount(), cw1Var.getResourceProvider(), nf2Var.getContext(), nf2Var.a);
                    s99Var.n1 = 1.0f;
                    s99Var.setWillNotDraw(false);
                    nf2Var.b = s99Var;
                    int M = pl.M(4.0f);
                    if (qf6.a0) {
                        b = 0;
                    } else {
                        b = b4;
                    }
                    int i2 = M + b;
                    int M2 = pl.M(4.0f);
                    int M3 = pl.M(4.0f);
                    if (!qf6.a0) {
                        b4 = 0;
                    }
                    s99Var.setPadding(i2, M2, M3 + b4, pl.M(b3));
                    nf2Var.b.setDelegate(new ls9(nf2Var, (byte) 21));
                    nf2Var.b.setClipChildren(false);
                    nf2Var.b.setClipToPadding(false);
                    nf2Var.addView(nf2Var.b, sye.e(-2, b3 + 70, 5));
                }
                nf2Var.c(false);
                if (nf2Var.b.isEnabled()) {
                    nf2Var.y = true;
                    nf2Var.b.m(nf2Var.e, cw1Var.s8, true);
                    nf2Var.b.p(false);
                    return;
                }
                nf2Var.y = false;
                nf2Var.b.setTransitionProgress(1.0f);
                return;
        }
    }
}
