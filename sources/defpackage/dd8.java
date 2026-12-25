package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class dd8 implements Runnable {
    public final byte a;
    public final hd8 b;
    public final sua c;

    public dd8(hd8 hd8Var, sua suaVar, byte b) {
        this.a = b;
        this.b = hd8Var;
        this.c = suaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        sua suaVar = this.c;
        hd8 hd8Var = this.b;
        switch (b) {
            case 0:
                hd8Var.c = suaVar;
                RectF rectF = hd8Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    hd8Var.h = rectF;
                }
                hd8Var.c.a(rectF);
                dv8 dv8Var = hd8Var.a;
                if (dv8Var != null) {
                    dv8Var.k2();
                    return;
                }
                return;
            default:
                if (suaVar != null && hd8Var.q == 0) {
                    hd8Var.q = c6c.b(hd8Var.g);
                }
                boolean z3 = hd8Var.H;
                if (suaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (suaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    hd8Var.H = z2;
                    ValueAnimator valueAnimator = hd8Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        hd8Var.K = null;
                    }
                    float f2 = hd8Var.I;
                    if (hd8Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    hd8Var.K = ofFloat;
                    ofFloat.addUpdateListener(new cd8(hd8Var, (byte) 0));
                    hd8Var.K.addListener(new gd8(hd8Var, (byte) 0));
                    hd8Var.K.setInterpolator(k93.h);
                    hd8Var.K.start();
                    hd8Var.d = suaVar;
                    dv8 dv8Var2 = hd8Var.a;
                    if (dv8Var2 != null) {
                        dv8Var2.k2();
                    }
                    if (hd8Var.H) {
                        sz0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (suaVar != hd8Var.d) {
                    hd8Var.d = suaVar;
                    dv8 dv8Var3 = hd8Var.a;
                    if (dv8Var3 != null) {
                        dv8Var3.k2();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
