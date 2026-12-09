package defpackage;

import android.animation.AnimatorSet;
import android.animation.ValueAnimator;
import android.view.View;
import android.view.animation.OvershootInterpolator;
public final class nw4 implements Runnable {
    public final byte a;
    public final float b;
    public final float c;
    public final Object d;

    public nw4(Object obj, float f, float f2, byte b) {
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
                ow4 ow4Var = (ow4) obj;
                tw4 tw4Var = ow4Var.b;
                ValueAnimator valueAnimator = tw4Var.d0;
                lw4 lw4Var = tw4Var.i0;
                lw4 lw4Var2 = tw4Var.h0;
                if (valueAnimator != null) {
                    valueAnimator.removeAllListeners();
                    tw4Var.d0.cancel();
                    tw4Var.d0 = null;
                }
                AnimatorSet animatorSet = tw4Var.e0;
                if (animatorSet != null) {
                    animatorSet.removeAllListeners();
                    tw4Var.e0.cancel();
                    tw4Var.e0 = null;
                }
                if (Math.abs(tw4Var.b.d) > 10.0f) {
                    tw4Var.l();
                    return;
                }
                bm.r(tw4Var.f0);
                tw4Var.e0 = new AnimatorSet();
                ValueAnimator ofFloat = ValueAnimator.ofFloat(tw4Var.b.d, f2);
                ofFloat.addUpdateListener(lw4Var2);
                ofFloat.setDuration(220L);
                t63 t63Var = t63.h;
                ofFloat.setInterpolator(t63Var);
                ValueAnimator ofFloat2 = ValueAnimator.ofFloat(f2, 0.0f);
                ofFloat2.addUpdateListener(lw4Var2);
                ofFloat2.setStartDelay(220L);
                ofFloat2.setDuration(600L);
                OvershootInterpolator overshootInterpolator = bm.H;
                ofFloat2.setInterpolator(overshootInterpolator);
                ValueAnimator ofFloat3 = ValueAnimator.ofFloat(tw4Var.b.i, f);
                ofFloat3.addUpdateListener(lw4Var);
                ofFloat3.setDuration(220L);
                ofFloat3.setInterpolator(t63Var);
                ValueAnimator ofFloat4 = ValueAnimator.ofFloat(f, 0.0f);
                ofFloat4.addUpdateListener(lw4Var);
                ofFloat4.setStartDelay(220L);
                ofFloat4.setDuration(600L);
                ofFloat4.setInterpolator(overshootInterpolator);
                tw4Var.e0.playTogether(ofFloat, ofFloat2, ofFloat3, ofFloat4);
                tw4Var.e0.addListener(new ni2(ow4Var, (byte) 29));
                tw4Var.e0.start();
                return;
            default:
                hf9 hf9Var = (hf9) ((xz5) obj).b;
                if (hf9Var.d1 != null && (view = hf9Var.M1) != null) {
                    hf9Var.r1(view, f2, f, true);
                    hf9Var.d1 = null;
                    return;
                }
                return;
        }
    }
}
