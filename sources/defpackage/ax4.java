package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class ax4 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public ax4(Object obj, float f, float f2, byte b) {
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
                bx4 bx4Var = (bx4) obj;
                gx4 gx4Var = bx4Var.b;
                ValueAnimator valueAnimator = gx4Var.d0;
                yw4 yw4Var = gx4Var.i0;
                yw4 yw4Var2 = gx4Var.h0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    gx4Var.d0.cancel();
                    gx4Var.d0 = null;
                }
                AnimatorSet animatorSet = gx4Var.e0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    gx4Var.e0.cancel();
                    gx4Var.e0 = null;
                }
                if (Math.abs(gx4Var.b.d) > 10.0f) {
                    gx4Var.l();
                    return;
                }
                bm.r(gx4Var.f0);
                gx4Var.e0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(gx4Var.b.d, f2);
                ofFloat.addUpdateListener(yw4Var2);
                ofFloat.setDuration(220L);
                f73 f73Var = f73.h;
                ofFloat.setInterpolator(f73Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(yw4Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = bm.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(gx4Var.b.i, f);
                ofFloat3.addUpdateListener(yw4Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(f73Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(yw4Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                gx4Var.e0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                gx4Var.e0.addListener(new zi2(bx4Var, (byte) 29));
                gx4Var.e0.start();
                return;
            default:
                dg9 dg9Var = (dg9) ((t06) obj).b;
                if (dg9Var.d1 != null && (view = dg9Var.M1) != null) {
                    dg9Var.r1(view, f2, f, true);
                    dg9Var.d1 = null;
                    return;
                }
                return;
        }
    }
}
