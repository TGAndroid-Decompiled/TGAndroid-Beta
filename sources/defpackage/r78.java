package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class r78 implements Runnable {
    public final byte a;
    public final v78 b;
    public final coa c;

    public r78(v78 v78Var, coa coaVar, byte b) {
        this.a = b;
        this.b = v78Var;
        this.c = coaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        coa coaVar = this.c;
        v78 v78Var = this.b;
        switch (b) {
            case 0:
                v78Var.c = coaVar;
                RectF rectF = v78Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    v78Var.h = rectF;
                }
                v78Var.c.a(rectF);
                hm8 hm8Var = v78Var.a;
                if (hm8Var != null) {
                    hm8Var.A2();
                    return;
                }
                return;
            default:
                if (coaVar != null && v78Var.q == 0) {
                    v78Var.q = nzb.b(v78Var.g);
                }
                boolean z3 = v78Var.H;
                if (coaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (coaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    v78Var.H = z2;
                    ValueAnimator valueAnimator = v78Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        v78Var.K = null;
                    }
                    float f2 = v78Var.I;
                    if (v78Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    v78Var.K = ofFloat;
                    ofFloat.addUpdateListener(new q78(v78Var, (byte) 0));
                    v78Var.K.addListener(new u78(v78Var, (byte) 0));
                    v78Var.K.setInterpolator(a73.h);
                    v78Var.K.start();
                    v78Var.d = coaVar;
                    hm8 hm8Var2 = v78Var.a;
                    if (hm8Var2 != null) {
                        hm8Var2.A2();
                    }
                    if (v78Var.H) {
                        cy0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (coaVar != v78Var.d) {
                    v78Var.d = coaVar;
                    hm8 hm8Var3 = v78Var.a;
                    if (hm8Var3 != null) {
                        hm8Var3.A2();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
