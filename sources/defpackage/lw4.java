package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class lw4 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public lw4(Object obj, float f, float f2, byte b) {
        this.a = b;
        this.d = obj;
        this.b = f;
        this.c = f2;
    }

    @Override
    public final void run() {
        View view;
        byte b = this.a;
        float f = this.c;
        float f2 = this.b;
        Object obj = this.d;
        switch (b) {
            case 0:
                mw4 mw4Var = (mw4) obj;
                rw4 rw4Var = mw4Var.b;
                ValueAnimator valueAnimator = rw4Var.d0;
                jw4 jw4Var = rw4Var.i0;
                jw4 jw4Var2 = rw4Var.h0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    rw4Var.d0.cancel();
                    rw4Var.d0 = null;
                }
                AnimatorSet animatorSet = rw4Var.e0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    rw4Var.e0.cancel();
                    rw4Var.e0 = null;
                }
                if (Math.abs(rw4Var.b.d) > 10.0f) {
                    rw4Var.l();
                    return;
                }
                am.r(rw4Var.f0);
                rw4Var.e0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(rw4Var.b.d, f2);
                ofFloat.addUpdateListener(jw4Var2);
                ofFloat.setDuration(220L);
                r63 r63Var = r63.h;
                ofFloat.setInterpolator(r63Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(jw4Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = am.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(rw4Var.b.i, f);
                ofFloat3.addUpdateListener(jw4Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(r63Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(jw4Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                rw4Var.e0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                rw4Var.e0.addListener(new ni2(mw4Var, (byte) 29));
                rw4Var.e0.start();
                return;
            default:
                ye9 ye9Var = (ye9) ((vz5) obj).b;
                if (ye9Var.d1 != null && (view = ye9Var.M1) != null) {
                    ye9Var.r1(view, f2, f, true);
                    ye9Var.d1 = null;
                    return;
                }
                return;
        }
    }
}
