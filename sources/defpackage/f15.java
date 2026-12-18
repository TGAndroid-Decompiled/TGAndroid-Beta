package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class f15 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public f15(Object obj, float f, float f2, byte b) {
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
                h15 h15Var = (h15) obj;
                m15 m15Var = h15Var.b;
                ValueAnimator valueAnimator = m15Var.g0;
                d15 d15Var = m15Var.l0;
                d15 d15Var2 = m15Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    m15Var.g0.cancel();
                    m15Var.g0 = null;
                }
                AnimatorSet animatorSet = m15Var.h0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    m15Var.h0.cancel();
                    m15Var.h0 = null;
                }
                if (Math.abs(m15Var.b.d) > 10.0f) {
                    m15Var.l();
                    return;
                }
                cm.r(m15Var.i0);
                m15Var.h0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(m15Var.b.d, f2);
                ofFloat.addUpdateListener(d15Var2);
                ofFloat.setDuration(220L);
                i83 i83Var = i83.h;
                ofFloat.setInterpolator(i83Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(d15Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = cm.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(m15Var.b.i, f);
                ofFloat3.addUpdateListener(d15Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(i83Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(d15Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                m15Var.h0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                m15Var.h0.addListener(new g15(h15Var, (byte) 0));
                m15Var.h0.start();
                return;
            default:
                bn9 bn9Var = (bn9) ((z56) obj).b;
                if (bn9Var.g1 != null && (view = bn9Var.P1) != null) {
                    bn9Var.r1(view, f2, f, true);
                    bn9Var.g1 = null;
                    return;
                }
                return;
        }
    }
}
