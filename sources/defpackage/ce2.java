package defpackage;
public final class ce2 implements Runnable {
    public final byte a;
    public final fe2 b;

    public ce2(fe2 fe2Var, byte b) {
        this.a = b;
        this.b = fe2Var;
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        byte b;
        byte b2 = this.a;
        fe2 fe2Var = this.b;
        switch (b2) {
            case 0:
                fe2Var.c(true);
                return;
            default:
                fe2Var.e = fe2Var.b();
                byte b3 = fe2Var.f;
                byte b4 = fe2Var.h;
                cv1 cv1Var = fe2Var.a;
                if (fe2Var.b == null) {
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
                    ?? q69Var = new q69(i, cv1Var.getCurrentAccount(), cv1Var.getResourceProvider(), fe2Var.getContext(), fe2Var.a);
                    q69Var.n1 = 1.0f;
                    q69Var.setWillNotDraw(false);
                    fe2Var.b = q69Var;
                    int M = gl.M(4.0f);
                    if (sc6.a0) {
                        b = 0;
                    } else {
                        b = b4;
                    }
                    int i2 = M + b;
                    int M2 = gl.M(4.0f);
                    int M3 = gl.M(4.0f);
                    if (!sc6.a0) {
                        b4 = 0;
                    }
                    q69Var.setPadding(i2, M2, M3 + b4, gl.M(b3));
                    fe2Var.b.setDelegate(new wj6(fe2Var, (byte) 19));
                    fe2Var.b.setClipChildren(false);
                    fe2Var.b.setClipToPadding(false);
                    fe2Var.addView(fe2Var.b, que.e(-2, b3 + 70, 5));
                }
                fe2Var.c(false);
                if (fe2Var.b.isEnabled()) {
                    fe2Var.y = true;
                    fe2Var.b.m(fe2Var.e, cv1Var.r8, true);
                    fe2Var.b.p(false);
                    return;
                }
                fe2Var.y = false;
                fe2Var.b.setTransitionProgress(1.0f);
                return;
        }
    }
}
