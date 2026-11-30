package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class n08 implements Runnable {
    public final byte a;
    public final r08 b;
    public final mga c;

    public n08(r08 r08Var, mga mgaVar, byte b) {
        this.a = b;
        this.b = r08Var;
        this.c = mgaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        mga mgaVar = this.c;
        r08 r08Var = this.b;
        switch (b) {
            case 0:
                r08Var.c = mgaVar;
                RectF rectF = r08Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    r08Var.h = rectF;
                }
                r08Var.c.a(rectF);
                es8 es8Var = r08Var.a;
                if (es8Var != null) {
                    es8Var.a0();
                    return;
                }
                return;
            default:
                if (mgaVar != null && r08Var.q == 0) {
                    r08Var.q = wqb.b(r08Var.g);
                }
                boolean z3 = r08Var.H;
                if (mgaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (mgaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    r08Var.H = z2;
                    ValueAnimator valueAnimator = r08Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        r08Var.K = null;
                    }
                    float f2 = r08Var.I;
                    if (r08Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    r08Var.K = ofFloat;
                    ofFloat.addUpdateListener(new m08(r08Var, (byte) 0));
                    r08Var.K.addListener(new q08(r08Var, (byte) 0));
                    r08Var.K.setInterpolator(v43.h);
                    r08Var.K.start();
                    r08Var.d = mgaVar;
                    es8 es8Var2 = r08Var.a;
                    if (es8Var2 != null) {
                        es8Var2.a0();
                    }
                    if (r08Var.H) {
                        yw0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (mgaVar != r08Var.d) {
                    r08Var.d = mgaVar;
                    es8 es8Var3 = r08Var.a;
                    if (es8Var3 != null) {
                        es8Var3.a0();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
