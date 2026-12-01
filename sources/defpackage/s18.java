package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class s18 implements Runnable {
    public final byte a;
    public final w18 b;
    public final rha c;

    public s18(w18 w18Var, rha rhaVar, byte b) {
        this.a = b;
        this.b = w18Var;
        this.c = rhaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        rha rhaVar = this.c;
        w18 w18Var = this.b;
        switch (b) {
            case 0:
                w18Var.c = rhaVar;
                RectF rectF = w18Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    w18Var.h = rectF;
                }
                w18Var.c.a(rectF);
                jc9 jc9Var = w18Var.a;
                if (jc9Var != null) {
                    jc9Var.f0();
                    return;
                }
                return;
            default:
                if (rhaVar != null && w18Var.q == 0) {
                    w18Var.q = dsb.b(w18Var.g);
                }
                boolean z3 = w18Var.H;
                if (rhaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (rhaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    w18Var.H = z2;
                    ValueAnimator valueAnimator = w18Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        w18Var.K = null;
                    }
                    float f2 = w18Var.I;
                    if (w18Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    w18Var.K = ofFloat;
                    ofFloat.addUpdateListener(new r18(w18Var, (byte) 0));
                    w18Var.K.addListener(new v18(w18Var, (byte) 0));
                    w18Var.K.setInterpolator(q53.h);
                    w18Var.K.start();
                    w18Var.d = rhaVar;
                    jc9 jc9Var2 = w18Var.a;
                    if (jc9Var2 != null) {
                        jc9Var2.f0();
                    }
                    if (w18Var.H) {
                        jx0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (rhaVar != w18Var.d) {
                    w18Var.d = rhaVar;
                    jc9 jc9Var3 = w18Var.a;
                    if (jc9Var3 != null) {
                        jc9Var3.f0();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
