package defpackage;
public final class de2 implements Runnable {
    public final byte a;
    public final ge2 b;

    public de2(ge2 ge2Var, byte b) {
        this.a = b;
        this.b = ge2Var;
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        byte b;
        byte b2 = this.a;
        ge2 ge2Var = this.b;
        switch (b2) {
            case 0:
                ge2Var.c(true);
                return;
            default:
                ge2Var.e = ge2Var.b();
                byte b3 = ge2Var.f;
                byte b4 = ge2Var.h;
                cv1 cv1Var = ge2Var.a;
                if (ge2Var.b == null) {
                    if (cv1Var.getUserConfig().e() == cv1Var.a()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = 3;
                    } else {
                        i = 0;
                    }
                    ?? w79Var = new w79(i, cv1Var.getCurrentAccount(), cv1Var.getResourceProvider(), ge2Var.getContext(), ge2Var.a);
                    w79Var.n1 = 1.0f;
                    w79Var.setWillNotDraw(false);
                    ge2Var.b = w79Var;
                    int M = hl.M(4.0f);
                    if (xd6.a0) {
                        b = 0;
                    } else {
                        b = b4;
                    }
                    int i2 = M + b;
                    int M2 = hl.M(4.0f);
                    int M3 = hl.M(4.0f);
                    if (!xd6.a0) {
                        b4 = 0;
                    }
                    w79Var.setPadding(i2, M2, M3 + b4, hl.M(b3));
                    ge2Var.b.setDelegate(new al6(ge2Var, (byte) 18));
                    ge2Var.b.setClipChildren(false);
                    ge2Var.b.setClipToPadding(false);
                    ge2Var.addView(ge2Var.b, rwe.e(-2, b3 + 70, 5));
                }
                ge2Var.c(false);
                if (ge2Var.b.isEnabled()) {
                    ge2Var.y = true;
                    ge2Var.b.m(ge2Var.e, cv1Var.s8, true);
                    ge2Var.b.p(false);
                    return;
                }
                ge2Var.y = false;
                ge2Var.b.setTransitionProgress(1.0f);
                return;
        }
    }
}
