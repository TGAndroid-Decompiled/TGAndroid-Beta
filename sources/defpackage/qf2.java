package defpackage;
public final class qf2 implements Runnable {
    public final byte a;
    public final sf2 b;

    public qf2(sf2 sf2Var, byte b) {
        this.a = b;
        this.b = sf2Var;
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        byte b;
        byte b2 = this.a;
        sf2 sf2Var = this.b;
        switch (b2) {
            case 0:
                sf2Var.c(true);
                return;
            default:
                sf2Var.e = sf2Var.b();
                byte b3 = sf2Var.f;
                byte b4 = sf2Var.h;
                yv1 yv1Var = sf2Var.a;
                if (sf2Var.b == null) {
                    if (yv1Var.getUserConfig().e() == yv1Var.a()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = 3;
                    } else {
                        i = 0;
                    }
                    ?? ne9Var = new ne9(i, yv1Var.getCurrentAccount(), yv1Var.getResourceProvider(), sf2Var.getContext(), sf2Var.a);
                    ne9Var.q1 = 1.0f;
                    ne9Var.setWillNotDraw(false);
                    sf2Var.b = ne9Var;
                    int M = nm.M(4.0f);
                    if (fj6.a0) {
                        b = 0;
                    } else {
                        b = b4;
                    }
                    int i2 = M + b;
                    int M2 = nm.M(4.0f);
                    int M3 = nm.M(4.0f);
                    if (!fj6.a0) {
                        b4 = 0;
                    }
                    ne9Var.setPadding(i2, M2, M3 + b4, nm.M(b3));
                    sf2Var.b.setDelegate(new sw9(sf2Var, (byte) 23));
                    sf2Var.b.setClipChildren(false);
                    sf2Var.b.setClipToPadding(false);
                    sf2Var.addView(sf2Var.b, euh.e(-2, b3 + 70, 5));
                }
                sf2Var.c(false);
                if (sf2Var.b.isEnabled()) {
                    sf2Var.y = true;
                    sf2Var.b.m(sf2Var.e, yv1Var.y8, true);
                    sf2Var.b.p(false);
                    return;
                }
                sf2Var.y = false;
                sf2Var.b.setTransitionProgress(1.0f);
                return;
        }
    }
}
