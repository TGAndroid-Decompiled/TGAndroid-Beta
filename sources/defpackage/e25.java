package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class e25 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public e25(Object obj, float f, float f2, byte b) {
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
                f25 f25Var = (f25) obj;
                k25 k25Var = f25Var.b;
                ValueAnimator valueAnimator = k25Var.g0;
                c25 c25Var = k25Var.l0;
                c25 c25Var2 = k25Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    k25Var.g0.cancel();
                    k25Var.g0 = null;
                }
                AnimatorSet animatorSet = k25Var.h0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    k25Var.h0.cancel();
                    k25Var.h0 = null;
                }
                if (Math.abs(k25Var.b.d) > 10.0f) {
                    k25Var.l();
                    return;
                }
                an.r(k25Var.i0);
                k25Var.h0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(k25Var.b.d, f2);
                ofFloat.addUpdateListener(c25Var2);
                ofFloat.setDuration(220L);
                d93 d93Var = d93.h;
                ofFloat.setInterpolator(d93Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(c25Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = an.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(k25Var.b.i, f);
                ofFloat3.addUpdateListener(c25Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(d93Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(c25Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                k25Var.h0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                k25Var.h0.addListener(new jo4(f25Var, (byte) 2));
                k25Var.h0.start();
                return;
            default:
                oo9 oo9Var = (oo9) ((z66) obj).b;
                if (oo9Var.g1 != null && (view = oo9Var.P1) != null) {
                    oo9Var.s1(view, f2, f, true);
                    oo9Var.g1 = null;
                    return;
                }
                return;
        }
    }
}
