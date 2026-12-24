package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class de8 implements Runnable {
    public final byte a;
    public final he8 b;
    public final sva c;

    public de8(he8 he8Var, sva svaVar, byte b) {
        this.a = b;
        this.b = he8Var;
        this.c = svaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        sva svaVar = this.c;
        he8 he8Var = this.b;
        switch (b) {
            case 0:
                he8Var.c = svaVar;
                RectF rectF = he8Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    he8Var.h = rectF;
                }
                he8Var.c.a(rectF);
                dw8 dw8Var = he8Var.a;
                if (dw8Var != null) {
                    dw8Var.k2();
                    return;
                }
                return;
            default:
                if (svaVar != null && he8Var.q == 0) {
                    he8Var.q = j7c.b(he8Var.g);
                }
                boolean z3 = he8Var.H;
                if (svaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (svaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    he8Var.H = z2;
                    ValueAnimator valueAnimator = he8Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        he8Var.K = null;
                    }
                    float f2 = he8Var.I;
                    if (he8Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    he8Var.K = ofFloat;
                    ofFloat.addUpdateListener(new ce8(he8Var, (byte) 0));
                    he8Var.K.addListener(new ge8(he8Var, (byte) 0));
                    he8Var.K.setInterpolator(m93.h);
                    he8Var.K.start();
                    he8Var.d = svaVar;
                    dw8 dw8Var2 = he8Var.a;
                    if (dw8Var2 != null) {
                        dw8Var2.k2();
                    }
                    if (he8Var.H) {
                        tz0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (svaVar != he8Var.d) {
                    he8Var.d = svaVar;
                    dw8 dw8Var3 = he8Var.a;
                    if (dw8Var3 != null) {
                        dw8Var3.k2();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
