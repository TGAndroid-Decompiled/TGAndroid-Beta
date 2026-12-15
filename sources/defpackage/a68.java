package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class a68 implements Runnable {
    public final byte a;
    public final e68 b;
    public final ema c;

    public a68(e68 e68Var, ema emaVar, byte b) {
        this.a = b;
        this.b = e68Var;
        this.c = emaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        ema emaVar = this.c;
        e68 e68Var = this.b;
        switch (b) {
            case 0:
                e68Var.c = emaVar;
                RectF rectF = e68Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    e68Var.h = rectF;
                }
                e68Var.c.a(rectF);
                lv8 lv8Var = e68Var.a;
                if (lv8Var != null) {
                    lv8Var.o2();
                    return;
                }
                return;
            default:
                if (emaVar != null && e68Var.q == 0) {
                    e68Var.q = gxb.b(e68Var.g);
                }
                boolean z3 = e68Var.H;
                if (emaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (emaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    e68Var.H = z2;
                    ValueAnimator valueAnimator = e68Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        e68Var.K = null;
                    }
                    float f2 = e68Var.I;
                    if (e68Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    e68Var.K = ofFloat;
                    ofFloat.addUpdateListener(new z58(e68Var, (byte) 0));
                    e68Var.K.addListener(new d68(e68Var, (byte) 0));
                    e68Var.K.setInterpolator(f73.h);
                    e68Var.K.start();
                    e68Var.d = emaVar;
                    lv8 lv8Var2 = e68Var.a;
                    if (lv8Var2 != null) {
                        lv8Var2.o2();
                    }
                    if (e68Var.H) {
                        gy0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (emaVar != e68Var.d) {
                    e68Var.d = emaVar;
                    lv8 lv8Var3 = e68Var.a;
                    if (lv8Var3 != null) {
                        lv8Var3.o2();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
