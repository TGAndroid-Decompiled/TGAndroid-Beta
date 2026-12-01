package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class o18 implements Runnable {
    public final byte a;
    public final s18 b;
    public final nha c;

    public o18(s18 s18Var, nha nhaVar, byte b) {
        this.a = b;
        this.b = s18Var;
        this.c = nhaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        nha nhaVar = this.c;
        s18 s18Var = this.b;
        switch (b) {
            case 0:
                s18Var.c = nhaVar;
                RectF rectF = s18Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    s18Var.h = rectF;
                }
                s18Var.c.a(rectF);
                fc9 fc9Var = s18Var.a;
                if (fc9Var != null) {
                    fc9Var.f0();
                    return;
                }
                return;
            default:
                if (nhaVar != null && s18Var.q == 0) {
                    s18Var.q = yrb.b(s18Var.g);
                }
                boolean z3 = s18Var.H;
                if (nhaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (nhaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    s18Var.H = z2;
                    ValueAnimator valueAnimator = s18Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        s18Var.K = null;
                    }
                    float f2 = s18Var.I;
                    if (s18Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    s18Var.K = ofFloat;
                    ofFloat.addUpdateListener(new n18(s18Var, (byte) 0));
                    s18Var.K.addListener(new r18(s18Var, (byte) 0));
                    s18Var.K.setInterpolator(q53.h);
                    s18Var.K.start();
                    s18Var.d = nhaVar;
                    fc9 fc9Var2 = s18Var.a;
                    if (fc9Var2 != null) {
                        fc9Var2.f0();
                    }
                    if (s18Var.H) {
                        jx0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (nhaVar != s18Var.d) {
                    s18Var.d = nhaVar;
                    fc9 fc9Var3 = s18Var.a;
                    if (fc9Var3 != null) {
                        fc9Var3.f0();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
