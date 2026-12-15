package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class dx4 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public dx4(Object obj, float f, float f2, byte b) {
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
                ex4 ex4Var = (ex4) obj;
                jx4 jx4Var = ex4Var.b;
                ValueAnimator valueAnimator = jx4Var.d0;
                bx4 bx4Var = jx4Var.i0;
                bx4 bx4Var2 = jx4Var.h0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    jx4Var.d0.cancel();
                    jx4Var.d0 = null;
                }
                AnimatorSet animatorSet = jx4Var.e0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    jx4Var.e0.cancel();
                    jx4Var.e0 = null;
                }
                if (Math.abs(jx4Var.b.d) > 10.0f) {
                    jx4Var.l();
                    return;
                }
                bm.r(jx4Var.f0);
                jx4Var.e0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(jx4Var.b.d, f2);
                ofFloat.addUpdateListener(bx4Var2);
                ofFloat.setDuration(220L);
                f73 f73Var = f73.h;
                ofFloat.setInterpolator(f73Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(bx4Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = bm.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(jx4Var.b.i, f);
                ofFloat3.addUpdateListener(bx4Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(f73Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(bx4Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                jx4Var.e0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                jx4Var.e0.addListener(new zi2(ex4Var, (byte) 29));
                jx4Var.e0.start();
                return;
            default:
                gg9 gg9Var = (gg9) ((w06) obj).b;
                if (gg9Var.d1 != null && (view = gg9Var.M1) != null) {
                    gg9Var.r1(view, f2, f, true);
                    gg9Var.d1 = null;
                    return;
                }
                return;
        }
    }
}
