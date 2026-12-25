package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class i25 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public i25(Object obj, float f, float f2, byte b) {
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
                j25 j25Var = (j25) obj;
                o25 o25Var = j25Var.b;
                ValueAnimator valueAnimator = o25Var.g0;
                g25 g25Var = o25Var.l0;
                g25 g25Var2 = o25Var.k0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    o25Var.g0.cancel();
                    o25Var.g0 = null;
                }
                AnimatorSet animatorSet = o25Var.h0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    o25Var.h0.cancel();
                    o25Var.h0 = null;
                }
                if (Math.abs(o25Var.b.d) > 10.0f) {
                    o25Var.l();
                    return;
                }
                cn.r(o25Var.i0);
                o25Var.h0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(o25Var.b.d, f2);
                ofFloat.addUpdateListener(g25Var2);
                ofFloat.setDuration(220L);
                k93 k93Var = k93.h;
                ofFloat.setInterpolator(k93Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(g25Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = cn.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(o25Var.b.i, f);
                ofFloat3.addUpdateListener(g25Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(k93Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(g25Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                o25Var.h0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                o25Var.h0.addListener(new qo4(j25Var, (byte) 2));
                o25Var.h0.start();
                return;
            default:
                un9 un9Var = (un9) ((e76) obj).b;
                if (un9Var.g1 != null && (view = un9Var.P1) != null) {
                    un9Var.s1(view, f2, f, true);
                    un9Var.g1 = null;
                    return;
                }
                return;
        }
    }
}
