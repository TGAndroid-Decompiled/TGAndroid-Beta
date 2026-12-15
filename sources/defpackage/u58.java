package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class u58 implements Runnable {
    public final byte a;
    public final y58 b;
    public final yla c;

    public u58(y58 y58Var, yla ylaVar, byte b) {
        this.a = b;
        this.b = y58Var;
        this.c = ylaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        yla ylaVar = this.c;
        y58 y58Var = this.b;
        switch (b) {
            case 0:
                y58Var.c = ylaVar;
                RectF rectF = y58Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    y58Var.h = rectF;
                }
                y58Var.c.a(rectF);
                fv8 fv8Var = y58Var.a;
                if (fv8Var != null) {
                    fv8Var.o2();
                    return;
                }
                return;
            default:
                if (ylaVar != null && y58Var.q == 0) {
                    y58Var.q = vwb.b(y58Var.g);
                }
                boolean z3 = y58Var.H;
                if (ylaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (ylaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    y58Var.H = z2;
                    ValueAnimator valueAnimator = y58Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        y58Var.K = null;
                    }
                    float f2 = y58Var.I;
                    if (y58Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    y58Var.K = ofFloat;
                    ofFloat.addUpdateListener(new t58(y58Var, (byte) 0));
                    y58Var.K.addListener(new x58(y58Var, (byte) 0));
                    y58Var.K.setInterpolator(f73.h);
                    y58Var.K.start();
                    y58Var.d = ylaVar;
                    fv8 fv8Var2 = y58Var.a;
                    if (fv8Var2 != null) {
                        fv8Var2.o2();
                    }
                    if (y58Var.H) {
                        gy0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (ylaVar != y58Var.d) {
                    y58Var.d = ylaVar;
                    fv8 fv8Var3 = y58Var.a;
                    if (fv8Var3 != null) {
                        fv8Var3.o2();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
