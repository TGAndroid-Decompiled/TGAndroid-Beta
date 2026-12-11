package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class s48 implements Runnable {
    public final byte a;
    public final x48 b;
    public final oka c;

    public s48(x48 x48Var, oka okaVar, byte b) {
        this.a = b;
        this.b = x48Var;
        this.c = okaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        oka okaVar = this.c;
        x48 x48Var = this.b;
        switch (b) {
            case 0:
                x48Var.c = okaVar;
                RectF rectF = x48Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    x48Var.h = rectF;
                }
                x48Var.c.a(rectF);
                q79 q79Var = x48Var.a;
                if (q79Var != null) {
                    q79Var.V();
                    return;
                }
                return;
            default:
                if (okaVar != null && x48Var.q == 0) {
                    x48Var.q = ivb.b(x48Var.g);
                }
                boolean z3 = x48Var.H;
                if (okaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (okaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    x48Var.H = z2;
                    ValueAnimator valueAnimator = x48Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        x48Var.K = null;
                    }
                    float f2 = x48Var.I;
                    if (x48Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    x48Var.K = ofFloat;
                    ofFloat.addUpdateListener(new r48(x48Var, (byte) 0));
                    x48Var.K.addListener(new v48(x48Var, (byte) 0));
                    x48Var.K.setInterpolator(r63.h);
                    x48Var.K.start();
                    x48Var.d = okaVar;
                    q79 q79Var2 = x48Var.a;
                    if (q79Var2 != null) {
                        q79Var2.V();
                    }
                    if (x48Var.H) {
                        gy0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (okaVar != x48Var.d) {
                    x48Var.d = okaVar;
                    q79 q79Var3 = x48Var.a;
                    if (q79Var3 != null) {
                        q79Var3.V();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
