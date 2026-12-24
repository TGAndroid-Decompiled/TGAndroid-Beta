package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class k25 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public k25(Object obj, float f, float f2, byte b) {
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
                l25 l25Var = (l25) obj;
                q25 q25Var = l25Var.b;
                ValueAnimator valueAnimator = q25Var.g0;
                i25 i25Var = q25Var.l0;
                i25 i25Var2 = q25Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    q25Var.g0.cancel();
                    q25Var.g0 = null;
                }
                AnimatorSet animatorSet = q25Var.h0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    q25Var.h0.cancel();
                    q25Var.h0 = null;
                }
                if (Math.abs(q25Var.b.d) > 10.0f) {
                    q25Var.l();
                    return;
                }
                cn.r(q25Var.i0);
                q25Var.h0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(q25Var.b.d, f2);
                ofFloat.addUpdateListener(i25Var2);
                ofFloat.setDuration(220L);
                m93 m93Var = m93.h;
                ofFloat.setInterpolator(m93Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(i25Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = cn.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(q25Var.b.i, f);
                ofFloat3.addUpdateListener(i25Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(m93Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(i25Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                q25Var.h0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                q25Var.h0.addListener(new so4(l25Var, (byte) 2));
                q25Var.h0.start();
                return;
            default:
                uo9 uo9Var = (uo9) ((h76) obj).b;
                if (uo9Var.g1 != null && (view = uo9Var.P1) != null) {
                    uo9Var.s1(view, f2, f, true);
                    uo9Var.g1 = null;
                    return;
                }
                return;
        }
    }
}
