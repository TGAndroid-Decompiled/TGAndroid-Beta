package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class p38 implements Runnable {
    public final byte a;
    public final u38 b;
    public final oja c;

    public p38(u38 u38Var, oja ojaVar, byte b) {
        this.a = b;
        this.b = u38Var;
        this.c = ojaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        oja ojaVar = this.c;
        u38 u38Var = this.b;
        switch (b) {
            case 0:
                u38Var.c = ojaVar;
                RectF rectF = u38Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    u38Var.h = rectF;
                }
                u38Var.c.a(rectF);
                vp8 vp8Var = u38Var.a;
                if (vp8Var != null) {
                    vp8Var.c0();
                    return;
                }
                return;
            default:
                if (ojaVar != null && u38Var.q == 0) {
                    u38Var.q = jub.b(u38Var.g);
                }
                boolean z3 = u38Var.H;
                if (ojaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (ojaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    u38Var.H = z2;
                    ValueAnimator valueAnimator = u38Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        u38Var.K = null;
                    }
                    float f2 = u38Var.I;
                    if (u38Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    u38Var.K = ofFloat;
                    ofFloat.addUpdateListener(new o38(u38Var, (byte) 0));
                    u38Var.K.addListener(new t38(u38Var, (byte) 0));
                    u38Var.K.setInterpolator(j63.h);
                    u38Var.K.start();
                    u38Var.d = ojaVar;
                    vp8 vp8Var2 = u38Var.a;
                    if (vp8Var2 != null) {
                        vp8Var2.c0();
                    }
                    if (u38Var.H) {
                        wx0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (ojaVar != u38Var.d) {
                    u38Var.d = ojaVar;
                    vp8 vp8Var3 = u38Var.a;
                    if (vp8Var3 != null) {
                        vp8Var3.c0();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
