package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class fy4 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public fy4(Object obj, float f, float f2, byte b) {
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
                gy4 gy4Var = (gy4) obj;
                ly4 ly4Var = gy4Var.b;
                ValueAnimator valueAnimator = ly4Var.g0;
                dy4 dy4Var = ly4Var.l0;
                dy4 dy4Var2 = ly4Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    ly4Var.g0.cancel();
                    ly4Var.g0 = null;
                }
                AnimatorSet animatorSet = ly4Var.h0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    ly4Var.h0.cancel();
                    ly4Var.h0 = null;
                }
                if (Math.abs(ly4Var.b.d) > 10.0f) {
                    ly4Var.l();
                    return;
                }
                nm.r(ly4Var.i0);
                ly4Var.h0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(ly4Var.b.d, f2);
                ofFloat.addUpdateListener(dy4Var2);
                ofFloat.setDuration(220L);
                i63 i63Var = i63.h;
                ofFloat.setInterpolator(i63Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(dy4Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = nm.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(ly4Var.b.i, f);
                ofFloat3.addUpdateListener(dy4Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(i63Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(dy4Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                ly4Var.h0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                ly4Var.h0.addListener(new ui4(gy4Var, (byte) 3));
                ly4Var.h0.start();
                return;
            default:
                ch9 ch9Var = (ch9) ((i16) obj).b;
                if (ch9Var.g1 != null && (view = ch9Var.P1) != null) {
                    ch9Var.s1(view, f2, f, true);
                    ch9Var.g1 = null;
                    return;
                }
                return;
        }
    }
}
