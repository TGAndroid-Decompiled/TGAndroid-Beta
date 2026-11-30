package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class gz7 implements Runnable {
    public final byte a;
    public final kz7 b;
    public final gfa c;

    public gz7(kz7 kz7Var, gfa gfaVar, byte b) {
        this.a = b;
        this.b = kz7Var;
        this.c = gfaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        gfa gfaVar = this.c;
        kz7 kz7Var = this.b;
        switch (b) {
            case 0:
                kz7Var.c = gfaVar;
                RectF rectF = kz7Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    kz7Var.h = rectF;
                }
                kz7Var.c.a(rectF);
                ui4 ui4Var = kz7Var.a;
                if (ui4Var != null) {
                    ui4Var.v();
                    return;
                }
                return;
            default:
                if (gfaVar != null && kz7Var.q == 0) {
                    kz7Var.q = opb.b(kz7Var.g);
                }
                boolean z3 = kz7Var.H;
                if (gfaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (gfaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    kz7Var.H = z2;
                    ValueAnimator valueAnimator = kz7Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        kz7Var.K = null;
                    }
                    float f2 = kz7Var.I;
                    if (kz7Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    kz7Var.K = ofFloat;
                    ofFloat.addUpdateListener(new fz7(kz7Var, (byte) 0));
                    kz7Var.K.addListener(new jz7(kz7Var, (byte) 0));
                    kz7Var.K.setInterpolator(t43.h);
                    kz7Var.K.start();
                    kz7Var.d = gfaVar;
                    ui4 ui4Var2 = kz7Var.a;
                    if (ui4Var2 != null) {
                        ui4Var2.v();
                    }
                    if (kz7Var.H) {
                        yw0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (gfaVar != kz7Var.d) {
                    kz7Var.d = gfaVar;
                    ui4 ui4Var3 = kz7Var.a;
                    if (ui4Var3 != null) {
                        ui4Var3.v();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
