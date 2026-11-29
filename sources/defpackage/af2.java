package defpackage;
public final class af2 implements Runnable {
    public final byte a;
    public final cf2 b;

    public af2(cf2 cf2Var, byte b) {
        this.a = b;
        this.b = cf2Var;
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        byte b;
        byte b2 = this.a;
        cf2 cf2Var = this.b;
        switch (b2) {
            case 0:
                cf2Var.c(true);
                return;
            default:
                cf2Var.e = cf2Var.b();
                byte b3 = cf2Var.f;
                byte b4 = cf2Var.h;
                zv1 zv1Var = cf2Var.a;
                if (cf2Var.b == null) {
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
                    ?? x69Var = new x69(i, zv1Var.getCurrentAccount(), zv1Var.getResourceProvider(), cf2Var.getContext(), cf2Var.a);
                    x69Var.n1 = 1.0f;
                    x69Var.setWillNotDraw(false);
                    cf2Var.b = x69Var;
                    int L = hm.L(4.0f);
                    if (nd6.a0) {
                        b = 0;
                    } else {
                        b = b4;
                    }
                    int i2 = L + b;
                    int L2 = hm.L(4.0f);
                    int L3 = hm.L(4.0f);
                    if (!nd6.a0) {
                        b4 = 0;
                    }
                    x69Var.setPadding(i2, L2, L3 + b4, hm.L(b3));
                    cf2Var.b.setDelegate(new rk6(cf2Var, (byte) 18));
                    cf2Var.b.setClipChildren(false);
                    cf2Var.b.setClipToPadding(false);
                    cf2Var.addView(cf2Var.b, dve.e(-2, b3 + 70, 5));
                }
                cf2Var.c(false);
                if (cf2Var.b.isEnabled()) {
                    cf2Var.y = true;
                    cf2Var.b.m(cf2Var.e, zv1Var.r8, true);
                    cf2Var.b.p(false);
                    return;
                }
                cf2Var.y = false;
                cf2Var.b.setTransitionProgress(1.0f);
                return;
        }
    }
}
