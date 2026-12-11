package defpackage;
public final class sf2 implements Runnable {
    public final byte a;
    public final uf2 b;

    public sf2(uf2 uf2Var, byte b) {
        this.a = b;
        this.b = uf2Var;
    }

    @Override
    public final void run() {
        boolean z;
        int i;
        byte b;
        byte b2 = this.a;
        uf2 uf2Var = this.b;
        switch (b2) {
            case 0:
                uf2Var.c(true);
                return;
            default:
                uf2Var.e = uf2Var.b();
                byte b3 = uf2Var.f;
                byte b4 = uf2Var.h;
                hw1 hw1Var = uf2Var.a;
                if (uf2Var.b == null) {
                    if (hw1Var.getUserConfig().e() == hw1Var.a()) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (z) {
                        i = 3;
                    } else {
                        i = 0;
                    }
                    ?? ec9Var = new ec9(i, hw1Var.getCurrentAccount(), hw1Var.getResourceProvider(), uf2Var.getContext(), uf2Var.a);
                    ec9Var.n1 = 1.0f;
                    ec9Var.setWillNotDraw(false);
                    uf2Var.b = ec9Var;
                    int M = am.M(4.0f);
                    if (jh6.a0) {
                        b = 0;
                    } else {
                        b = b4;
                    }
                    int i2 = M + b;
                    int M2 = am.M(4.0f);
                    int M3 = am.M(4.0f);
                    if (!jh6.a0) {
                        b4 = 0;
                    }
                    ec9Var.setPadding(i2, M2, M3 + b4, am.M(b3));
                    uf2Var.b.setDelegate(new ou9(uf2Var, (byte) 24));
                    uf2Var.b.setClipChildren(false);
                    uf2Var.b.setClipToPadding(false);
                    uf2Var.addView(uf2Var.b, b1f.e(-2, b3 + 70, 5));
                }
                uf2Var.c(false);
                if (uf2Var.b.isEnabled()) {
                    uf2Var.y = true;
                    uf2Var.b.m(uf2Var.e, hw1Var.s8, true);
                    uf2Var.b.p(false);
                    return;
                }
                uf2Var.y = false;
                uf2Var.b.setTransitionProgress(1.0f);
                return;
        }
    }
}
