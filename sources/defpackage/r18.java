package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class r18 implements Runnable {
    public final byte a;
    public final v18 b;
    public final qha c;

    public r18(v18 v18Var, qha qhaVar, byte b) {
        this.a = b;
        this.b = v18Var;
        this.c = qhaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        qha qhaVar = this.c;
        v18 v18Var = this.b;
        switch (b) {
            case 0:
                v18Var.c = qhaVar;
                RectF rectF = v18Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    v18Var.h = rectF;
                }
                v18Var.c.a(rectF);
                ic9 ic9Var = v18Var.a;
                if (ic9Var != null) {
                    ic9Var.f0();
                    return;
                }
                return;
            default:
                if (qhaVar != null && v18Var.q == 0) {
                    v18Var.q = bsb.b(v18Var.g);
                }
                boolean z3 = v18Var.H;
                if (qhaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (qhaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    v18Var.H = z2;
                    ValueAnimator valueAnimator = v18Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        v18Var.K = null;
                    }
                    float f2 = v18Var.I;
                    if (v18Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    v18Var.K = ofFloat;
                    ofFloat.addUpdateListener(new q18(v18Var, (byte) 0));
                    v18Var.K.addListener(new u18(v18Var, (byte) 0));
                    v18Var.K.setInterpolator(q53.h);
                    v18Var.K.start();
                    v18Var.d = qhaVar;
                    ic9 ic9Var2 = v18Var.a;
                    if (ic9Var2 != null) {
                        ic9Var2.f0();
                    }
                    if (v18Var.H) {
                        jx0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (qhaVar != v18Var.d) {
                    v18Var.d = qhaVar;
                    ic9 ic9Var3 = v18Var.a;
                    if (ic9Var3 != null) {
                        ic9Var3.f0();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
