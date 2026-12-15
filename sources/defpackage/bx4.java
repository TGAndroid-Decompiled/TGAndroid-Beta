package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class bx4 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public bx4(Object obj, float f, float f2, byte b) {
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
                cx4 cx4Var = (cx4) obj;
                hx4 hx4Var = cx4Var.b;
                ValueAnimator valueAnimator = hx4Var.d0;
                zw4 zw4Var = hx4Var.i0;
                zw4 zw4Var2 = hx4Var.h0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    hx4Var.d0.cancel();
                    hx4Var.d0 = null;
                }
                AnimatorSet animatorSet = hx4Var.e0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    hx4Var.e0.cancel();
                    hx4Var.e0 = null;
                }
                if (Math.abs(hx4Var.b.d) > 10.0f) {
                    hx4Var.l();
                    return;
                }
                bm.r(hx4Var.f0);
                hx4Var.e0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(hx4Var.b.d, f2);
                ofFloat.addUpdateListener(zw4Var2);
                ofFloat.setDuration(220L);
                f73 f73Var = f73.h;
                ofFloat.setInterpolator(f73Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(zw4Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = bm.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(hx4Var.b.i, f);
                ofFloat3.addUpdateListener(zw4Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(f73Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(zw4Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                hx4Var.e0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                hx4Var.e0.addListener(new zi2(cx4Var, (byte) 29));
                hx4Var.e0.start();
                return;
            default:
                eg9 eg9Var = (eg9) ((u06) obj).b;
                if (eg9Var.d1 != null && (view = eg9Var.M1) != null) {
                    eg9Var.r1(view, f2, f, true);
                    eg9Var.d1 = null;
                    return;
                }
                return;
        }
    }
}
