package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class ix4 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public ix4(Object obj, float f, float f2, byte b) {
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
                jx4 jx4Var = (jx4) obj;
                ox4 ox4Var = jx4Var.b;
                ValueAnimator valueAnimator = ox4Var.d0;
                gx4 gx4Var = ox4Var.i0;
                gx4 gx4Var2 = ox4Var.h0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ox4Var.d0.cancel();
                    ox4Var.d0 = null;
                }
                AnimatorSet animatorSet = ox4Var.e0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    ox4Var.e0.cancel();
                    ox4Var.e0 = null;
                }
                if (Math.abs(ox4Var.b.d) > 10.0f) {
                    ox4Var.l();
                    return;
                }
                bm.r(ox4Var.f0);
                ox4Var.e0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ox4Var.b.d, f2);
                ofFloat.addUpdateListener(gx4Var2);
                ofFloat.setDuration(220L);
                a73 a73Var = a73.h;
                ofFloat.setInterpolator(a73Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(gx4Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = bm.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(ox4Var.b.i, f);
                ofFloat3.addUpdateListener(gx4Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(a73Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(gx4Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                ox4Var.e0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                ox4Var.e0.addListener(new zi2(jx4Var, (byte) 29));
                ox4Var.e0.start();
                return;
            default:
                bi9 bi9Var = (bi9) ((h16) obj).b;
                if (bi9Var.d1 != null && (view = bi9Var.M1) != null) {
                    bi9Var.s1(view, f2, f, true);
                    bi9Var.d1 = null;
                    return;
                }
                return;
        }
    }
}
