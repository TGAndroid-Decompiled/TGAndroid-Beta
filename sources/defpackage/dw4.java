package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class dw4 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public dw4(Object obj, float f, float f2, byte b) {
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
                ew4 ew4Var = (ew4) obj;
                jw4 jw4Var = ew4Var.b;
                ValueAnimator valueAnimator = jw4Var.d0;
                bw4 bw4Var = jw4Var.i0;
                bw4 bw4Var2 = jw4Var.h0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    jw4Var.d0.cancel();
                    jw4Var.d0 = null;
                }
                AnimatorSet animatorSet = jw4Var.e0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    jw4Var.e0.cancel();
                    jw4Var.e0 = null;
                }
                if (Math.abs(jw4Var.b.d) > 10.0f) {
                    jw4Var.l();
                    return;
                }
                pl.r(jw4Var.f0);
                jw4Var.e0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(jw4Var.b.d, f2);
                ofFloat.addUpdateListener(bw4Var2);
                ofFloat.setDuration(220L);
                j63 j63Var = j63.h;
                ofFloat.setInterpolator(j63Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(bw4Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = pl.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(jw4Var.b.i, f);
                ofFloat3.addUpdateListener(bw4Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(j63Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(bw4Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                jw4Var.e0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                jw4Var.e0.addListener(new ei2(ew4Var, (byte) 29));
                jw4Var.e0.start();
                return;
            default:
                td9 td9Var = (td9) ((oy5) obj).b;
                if (td9Var.d1 != null && (view = td9Var.M1) != null) {
                    td9Var.q1(view, f2, f, true);
                    td9Var.d1 = null;
                    return;
                }
                return;
        }
    }
}
