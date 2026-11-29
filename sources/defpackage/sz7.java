package defpackage;

import android.animation.ValueAnimator;
import android.graphics.RectF;
public final class sz7 implements Runnable {
    public final byte a;
    public final wz7 b;
    public final mfa c;

    public sz7(wz7 wz7Var, mfa mfaVar, byte b) {
        this.a = b;
        this.b = wz7Var;
        this.c = mfaVar;
    }

    @Override
    public final void run() {
        boolean z;
        boolean z2;
        float f;
        byte b = this.a;
        mfa mfaVar = this.c;
        wz7 wz7Var = this.b;
        switch (b) {
            case 0:
                wz7Var.c = mfaVar;
                RectF rectF = wz7Var.h;
                if (rectF == null) {
                    rectF = new RectF();
                    wz7Var.h = rectF;
                }
                wz7Var.c.a(rectF);
                dr8 dr8Var = wz7Var.a;
                if (dr8Var != null) {
                    dr8Var.a0();
                    return;
                }
                return;
            default:
                if (mfaVar != null && wz7Var.q == 0) {
                    wz7Var.q = zpb.b(wz7Var.g);
                }
                boolean z3 = wz7Var.H;
                if (mfaVar != null) {
                    z = true;
                } else {
                    z = false;
                }
                if (z3 != z) {
                    if (mfaVar != null) {
                        z2 = true;
                    } else {
                        z2 = false;
                    }
                    wz7Var.H = z2;
                    ValueAnimator valueAnimator = wz7Var.K;
                    if (valueAnimator != null) {
                        valueAnimator.cancel();
                        wz7Var.K = null;
                    }
                    float f2 = wz7Var.I;
                    if (wz7Var.H) {
                        f = 1.0f;
                    } else {
                        f = 0.0f;
                    }
                    ValueAnimator ofFloat = ValueAnimator.ofFloat(f2, f);
                    wz7Var.K = ofFloat;
                    ofFloat.addUpdateListener(new rz7(wz7Var, (byte) 0));
                    wz7Var.K.addListener(new vz7(wz7Var, (byte) 0));
                    wz7Var.K.setInterpolator(r53.h);
                    wz7Var.K.start();
                    wz7Var.d = mfaVar;
                    dr8 dr8Var2 = wz7Var.a;
                    if (dr8Var2 != null) {
                        dr8Var2.a0();
                    }
                    if (wz7Var.H) {
                        xx0.SELECTION_CHANGE.a();
                        return;
                    }
                    return;
                } else if (mfaVar != wz7Var.d) {
                    wz7Var.d = mfaVar;
                    dr8 dr8Var3 = wz7Var.a;
                    if (dr8Var3 != null) {
                        dr8Var3.a0();
                        return;
                    }
                    return;
                } else {
                    return;
                }
        }
    }
}
