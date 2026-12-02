package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class uv4 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public uv4(Object obj, float f, float f2, byte b) {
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
                vv4 vv4Var = (vv4) obj;
                aw4 aw4Var = vv4Var.b;
                ValueAnimator valueAnimator = aw4Var.d0;
                sv4 sv4Var = aw4Var.i0;
                sv4 sv4Var2 = aw4Var.h0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    aw4Var.d0.cancel();
                    aw4Var.d0 = null;
                }
                AnimatorSet animatorSet = aw4Var.e0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    aw4Var.e0.cancel();
                    aw4Var.e0 = null;
                }
                if (Math.abs(aw4Var.b.d) > 10.0f) {
                    aw4Var.l();
                    return;
                }
                ol.r(aw4Var.f0);
                aw4Var.e0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(aw4Var.b.d, f2);
                ofFloat.addUpdateListener(sv4Var2);
                ofFloat.setDuration(220L);
                j63 j63Var = j63.h;
                ofFloat.setInterpolator(j63Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(sv4Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = ol.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(aw4Var.b.i, f);
                ofFloat3.addUpdateListener(sv4Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(j63Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(sv4Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                aw4Var.e0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                aw4Var.e0.addListener(new ei2(vv4Var, (byte) 25));
                aw4Var.e0.start();
                return;
            default:
                mc9 mc9Var = (mc9) ((dy5) obj).b;
                if (mc9Var.d1 != null && (view = mc9Var.M1) != null) {
                    mc9Var.r1(view, f2, f, true);
                    mc9Var.d1 = null;
                    return;
                }
                return;
        }
    }
}
