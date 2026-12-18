package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class oc8 implements Runnable {
    public final byte a;
    public final sc8 b;
    public final cua c;

    public oc8(sc8 sc8Var, cua cuaVar, byte b) {
        this.a = b;
        this.b = sc8Var;
        this.c = cuaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        cua cuaVar = this.c;
        sc8 sc8Var = this.b;
        switch (b) {
            case 0:
                sc8Var.c = cuaVar;
                RectF rectF = sc8Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    sc8Var.h = rectF;
                }
                sc8Var.c.a(rectF);
                it8 it8Var = sc8Var.a;
                if (it8Var != null) {
                    it8Var.B1();
                    return;
                }
                return;
            default:
                if (cuaVar != null && sc8Var.q == 0) {
                    sc8Var.q = h5c.b(sc8Var.g);
                }
                boolean z3 = sc8Var.H;
                if (cuaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (cuaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    sc8Var.H = z2;
                    ValueAnimator valueAnimator = sc8Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        sc8Var.K = null;
                    }
                    float f2 = sc8Var.I;
                    if (sc8Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    sc8Var.K = ofFloat;
                    ofFloat.addUpdateListener(new nc8(sc8Var, (byte) 0));
                    sc8Var.K.addListener(new rc8(sc8Var, (byte) 0));
                    sc8Var.K.setInterpolator(i83.h);
                    sc8Var.K.start();
                    sc8Var.d = cuaVar;
                    it8 it8Var2 = sc8Var.a;
                    if (it8Var2 != null) {
                        it8Var2.B1();
                    }
                    if (sc8Var.H) {
                        uy0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (cuaVar != sc8Var.d) {
                    sc8Var.d = cuaVar;
                    it8 it8Var3 = sc8Var.a;
                    if (it8Var3 != null) {
                        it8Var3.B1();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
