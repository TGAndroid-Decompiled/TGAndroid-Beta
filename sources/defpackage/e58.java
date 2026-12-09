package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class e58 implements Runnable {
    public final byte a;
    public final i58 b;
    public final uka c;

    public e58(i58 i58Var, uka ukaVar, byte b) {
        this.a = b;
        this.b = i58Var;
        this.c = ukaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        uka ukaVar = this.c;
        i58 i58Var = this.b;
        switch (b) {
            case 0:
                i58Var.c = ukaVar;
                RectF rectF = i58Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    i58Var.h = rectF;
                }
                i58Var.c.a(rectF);
                tm4 tm4Var = i58Var.a;
                if (tm4Var != null) {
                    tm4Var.O();
                    return;
                }
                return;
            default:
                if (ukaVar != null && i58Var.q == 0) {
                    i58Var.q = mvb.b(i58Var.g);
                }
                boolean z3 = i58Var.H;
                if (ukaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (ukaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    i58Var.H = z2;
                    ValueAnimator valueAnimator = i58Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        i58Var.K = null;
                    }
                    float f2 = i58Var.I;
                    if (i58Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    i58Var.K = ofFloat;
                    ofFloat.addUpdateListener(new d58(i58Var, (byte) 0));
                    i58Var.K.addListener(new h58(i58Var, (byte) 0));
                    i58Var.K.setInterpolator(t63.h);
                    i58Var.K.start();
                    i58Var.d = ukaVar;
                    tm4 tm4Var2 = i58Var.a;
                    if (tm4Var2 != null) {
                        tm4Var2.O();
                    }
                    if (i58Var.H) {
                        gy0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (ukaVar != i58Var.d) {
                    i58Var.d = ukaVar;
                    tm4 tm4Var3 = i58Var.a;
                    if (tm4Var3 != null) {
                        tm4Var3.O();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
