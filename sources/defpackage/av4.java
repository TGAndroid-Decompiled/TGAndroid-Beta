package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class av4 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public av4(Object obj, float f, float f2, byte b) {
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
                bv4 bv4Var = (bv4) obj;
                gv4 gv4Var = bv4Var.b;
                ValueAnimator valueAnimator = gv4Var.d0;
                yu4 yu4Var = gv4Var.i0;
                yu4 yu4Var2 = gv4Var.h0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    gv4Var.d0.cancel();
                    gv4Var.d0 = null;
                }
                AnimatorSet animatorSet = gv4Var.e0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    gv4Var.e0.cancel();
                    gv4Var.e0 = null;
                }
                if (Math.abs(gv4Var.b.d) > 10.0f) {
                    gv4Var.l();
                    return;
                }
                gl.r(gv4Var.f0);
                gv4Var.e0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(gv4Var.b.d, f2);
                ofFloat.addUpdateListener(yu4Var2);
                ofFloat.setDuration(220L);
                q53 q53Var = q53.h;
                ofFloat.setInterpolator(q53Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(yu4Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = gl.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(gv4Var.b.i, f);
                ofFloat3.addUpdateListener(yu4Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(q53Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(yu4Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                gv4Var.e0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                gv4Var.e0.addListener(new rh2(bv4Var, (byte) 25));
                gv4Var.e0.start();
                return;
            default:
                qb9 qb9Var = (qb9) ((ix5) obj).b;
                if (qb9Var.d1 != null && (view = qb9Var.M1) != null) {
                    qb9Var.q1(view, f2, f, true);
                    qb9Var.d1 = null;
                    return;
                }
                return;
        }
    }
}
